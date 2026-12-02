// Run against a dedicated test database. Creates real users, products and orders.
import assert from 'node:assert/strict'
import { randomUUID } from 'node:crypto'

const base = process.env.API_BASE || 'http://localhost:3000/api'
const adminName = process.env.ADMIN_USERNAME
const adminPassword = process.env.ADMIN_PASSWORD
assert.ok(adminName && adminPassword, '请指定验收库管理员环境变量')

async function request(method, path, expected, body, token) {
  const headers = { 'Content-Type': 'application/json' }
  if (token) headers.Authorization = 'Bearer ' + token
  const response = await fetch(base + path, { method, headers, body: JSON.stringify(body) })
  const result = await response.json()
  assert.equal(response.status, expected, method + ' ' + path + ' ' + result.message)
  assert.equal(result.success, expected < 400)
  assert.equal(typeof result.message, 'string')
  assert.deepEqual(Object.keys(result).sort(), expected < 400 ? ['data','message','success'] : ['code','message','success'])
  return result
}

const suffix = randomUUID().slice(0, 8)
const account = { username: 'test_' + suffix, password: randomUUID() }
const health = await request('GET','/health',200)
assert.deepEqual(health.data,{service:'printhub-backend',status:'ok'})
const registration = await request('POST','/auth/register',201,account)
const user = registration.data.token
assert.equal(registration.message,'注册成功')
assert.equal((await request('POST','/auth/register',409,account)).message,'用户名已被注册')
assert.equal((await request('GET','/auth/me',200,undefined,user)).data.user.username,account.username)
const admin = (await request('POST','/auth/login',200,{username:adminName,password:adminPassword})).data.token
assert.equal((await request('GET','/orders',401)).message,'请先登录')
const catalog = (await request('GET','/products?pageSize=999',200)).data
assert.equal(catalog.pageSize,50)
const categories = (await request('GET','/categories',200)).data.items
assert.ok(categories.length)
const product = {name:'验收商品 '+suffix,category_id:categories[0].id,stock:1,price:12.34}
await request('POST','/products',403,product,user)
const path = '/products/'+(await request('POST','/products',201,product,admin)).data.id
const detail = (await request('GET',path,200)).data
assert.equal(detail.price,12.34)
assert.equal((await request('PUT',path,200,{description:'订单快照测试'},admin)).message,'商品已更新')
const payload = {recipient:'验收用户',phone:'010-12345678',address:'打印商城验收地址',items:[{productId:detail.id,quantity:1,price:0}]}
const before = (await request('GET','/orders',200,undefined,user)).data.items.length
const invalid = {...payload,items:[...payload.items,{productId:detail.id,quantity:1}]}
assert.equal((await request('POST','/orders',409,invalid,user)).code,'OUT_OF_STOCK')
assert.equal((await request('GET','/orders',200,undefined,user)).data.items.length,before)
assert.equal((await request('GET',path,200)).data.stock,1)
const attempts = await Promise.all([1,2].map(()=>fetch(base+'/orders',{
  method:'POST',headers:{Authorization:'Bearer '+user,'Content-Type':'application/json'},body:JSON.stringify(payload)
})))
assert.deepEqual(attempts.map(r=>r.status).sort(),[201,409])
const order = (await attempts.find(r=>r.status===201).json()).data
assert.equal(order.totalAmount,12.34)
assert.match(order.orderNo,/^PH\d{8}[A-F0-9]{8}$/)
const orderPath = '/orders/'+order.orderId
const snapshot = (await request('GET',orderPath,200,undefined,user)).data
assert.equal(snapshot.items[0].unit_price,12.34)
assert.equal((await request('GET',path,200)).data.stock,0)
const mine = (await request('GET','/orders',200,undefined,user)).data.items
assert.equal(mine.length,before+1)
assert.deepEqual(Object.keys(mine[0]).sort(),['created_at','id','order_no','recipient','status','total_amount'])
assert.equal((await request('GET',orderPath,404,undefined,admin)).message,'订单不存在')
const all=(await request('GET','/admin/orders',200,undefined,admin)).data.items
assert.equal(all.find(o=>o.id===order.orderId).item_count,1)
const statusPath='/admin'+orderPath+'/status'
assert.equal((await request('PATCH',statusPath,400,{status:'invalid'},admin)).message,'状态必须是：pending / paid / shipped / completed / cancelled')
assert.equal((await request('PATCH',statusPath,200,{status:'shipped'},admin)).data.status,'shipped')
assert.equal((await request('DELETE',path,200,undefined,admin)).message,'商品已下架')
assert.equal((await request('GET',path,200)).data.status,'off_shelf')
console.log('PASS 15 个接口、身份隔离、失败回滚与并发库存校验')
