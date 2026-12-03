# PrintHub 3D 打印商城

PrintHub 支持商品浏览、购物车、注册登录、结算、订单查询，以及后台商品与订单管理。

## 启动 Spring Boot 后端

准备 JDK 17、Maven 3.9、MySQL 和 Redis。前端使用 Node.js 22.5+ 与 npm。先启动 MySQL 和 Redis，再在项目根目录执行以下 PowerShell 命令。

```powershell
chcp 65001
$env:SPRING_PROFILES_ACTIVE = 'dev'
$env:DB_USERNAME = 'root'
$env:DB_PASSWORD = '<本机 MySQL 密码>'
$env:ADMIN_USERNAME = 'admin'
$env:ADMIN_PASSWORD = '<自行设置管理员密码>'
mvn -f backend-spring/pom.xml clean package
java -jar backend-spring/target/printhub-backend-1.0.0.jar
```

首次启动建立数据库表并写入 4 个分类和 12 件演示商品。数据库账号需要相应建库建表权限，也可以预先建立数据库。普通用户通过前端注册。管理员仅在提供环境变量且用户名尚未存在时创建，项目无预设密码。开发模式自动生成临时 JWT 密钥，可通过环境变量 JWT_SECRET 固定密钥。非开发环境必须提供至少 32 字节的 JWT_SECRET。可用 DATABASE_URL、REDIS_HOST、REDIS_PORT 和 FRONTEND_URL 覆盖连接配置。

已配置 Maven PATH 时，也可使用 `npm run dev:backend-java`。

## 启动前端

```powershell
npm --prefix frontend ci
npm run dev:frontend
```

- 商城 [localhost:5173](http://localhost:5173)
- 健康检查 [localhost:3000/api/health](http://localhost:3000/api/health)
- Swagger [localhost:3000/api/swagger-ui/index.html](http://localhost:3000/api/swagger-ui/index.html)

## 回滚到 Express

停止 Java 服务，执行 `npm run install:all` 和 `npm run dev:backend`。旧服务继续使用原 SQLite 文件及旧环境配置。切换后请重新登录；两个数据库的数据各自独立。

## 文档

- [接口](docs/API.md)
- [数据库](docs/DATABASE.md)
- [测试](docs/TESTING.md)
