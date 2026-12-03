# PrintHub MySQL 数据库

数据库为 printhub_db，生产部署可先执行以下 SQL。

```sql
CREATE DATABASE IF NOT EXISTS printhub_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE printhub_db;
```

完整五表 DDL、外键、索引与 CHECK 约束见 [init.sql](../backend-spring/src/main/resources/db/init.sql)。应用启动时执行该脚本；分类表为空时，在事务中执行 [seed.sql](../backend-spring/src/main/resources/db/seed.sql)。

商品单价使用 DECIMAL(10,2)，订单总额和明细小计使用 DECIMAL(20,2) 以容纳合法大额交易。下单按商品 ID 升序获取行锁，按请求顺序报告第一个无效商品，使用数据库价格建立订单快照并条件扣减库存。

MySQL 时间统一为上海本地时间，旧 SQLite 保存 UTC。本次从新库启动；如日后迁移历史时间，需加 8 小时。用户密码使用 BCrypt，超过 72 个 UTF-8 字节时先用 SHA-384 预处理。历史 SQLite 用户与订单保留在原库。
