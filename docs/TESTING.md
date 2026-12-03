# PrintHub 验收

使用独立 MySQL 验收库和 Redis DB 启动 Java 服务。按 README 设置管理员，测试终端使用同样的 ADMIN_USERNAME 和 ADMIN_PASSWORD。

```powershell
mvn -f backend-spring/pom.xml clean package
node backend-spring/tests/contract.mjs
npm run build:frontend
```

接口脚本覆盖全部 15 个操作，验证普通用户权限、订单归属、失败回滚、商品快照和库存为 1 时的并发下单。脚本会写入验收数据。可用 API_BASE 指定验收服务。

浏览器回归已覆盖首页、商品列表、商品详情、购物车、登录、结算、订单详情、我的订单和管理后台。Swagger UI 返回 200，OpenAPI 枚举 15 个操作，三类日志均产生记录。Redis 商品详情和分类缓存的 TTL 为 120 秒，商品编辑后对应详情缓存被删除。
