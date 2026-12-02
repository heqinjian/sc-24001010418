INSERT INTO categories(name, description) VALUES ('3D 打印机','FDM / 光固化桌面级与工业级打印机');
INSERT INTO categories(name, description) VALUES ('3D 打印耗材','PLA / ABS / PETG / TPU 等线材与树脂');
INSERT INTO categories(name, description) VALUES ('打印配件','喷嘴、热床、AMS、工具与备件');
INSERT INTO categories(name, description) VALUES ('3D 扫描设备','手持与桌面式三维扫描仪');
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'Bambu Lab P1P 组装型 3D 打印机', id, 2499.0, 12, '/images/products/bambu-p1p.jpg', 'CoreXY 结构，最高 500mm/s 打印速度，自动调平，支持多色扩展。', '成型体积 256×256×256mm；喷嘴温度 300℃；支持 PLA/PETG/ABS/TPU' FROM categories WHERE name='3D 打印机';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'Prusa MK4 免调平 3D 打印机', id, 3299.0, 5, '/images/products/prusa-mk4.jpg', '工业级免调平热床，网线远程管理，开源固件。', '成型体积 250×210×220mm；E3D 硬化钢喷嘴；网络联机打印' FROM categories WHERE name='3D 打印机';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'Anycubic Photon M3 光固化打印机', id, 1899.0, 8, '/images/products/anycubic-photon.jpg', '7.6 英寸 4K 黑白屏，高精度光敏树脂打印，适合手办与珠宝。', '成型体积 170×98×218mm；LCD 4K；波长 405nm' FROM categories WHERE name='3D 打印机';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'PLA+ 高亮耗材 1kg 橙色', id, 69.0, 48, '/images/products/pla-orange.jpg', '高韧性 PLA+，低气味，不翘边，适合日常展示件。', '直径 1.75mm；净重 1kg；推荐喷嘴 200-220℃' FROM categories WHERE name='3D 打印耗材';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'ABS 工程级耗材 1kg 黑色', id, 89.0, 60, '/images/products/abs-black.jpg', '耐热耐冲击，适合功能件与外壳，需封闭箱体使用。', '直径 1.75mm；净重 1kg；推荐喷嘴 240-260℃' FROM categories WHERE name='3D 打印耗材';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'PETG 耐水耗材 1kg 透明', id, 79.0, 35, '/images/products/petg-clear.jpg', '耐化学腐蚀、低吸湿，适合容器与户外件。', '直径 1.75mm；净重 1kg；推荐喷嘴 230-250℃' FROM categories WHERE name='3D 打印耗材';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT '水洗光敏树脂 1kg 灰色', id, 129.0, 20, '/images/products/resin-gray.jpg', '低气味水洗树脂，无需酒精清洗，适合桌面光固化。', '405nm；硬度 Shore D80；固化时间 2-3s' FROM categories WHERE name='3D 打印耗材';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT '硬化钢喷嘴 0.4mm 三件套', id, 45.0, 30, '/images/products/nozzle-set.jpg', '耐磨硬化钢，可打印碳纤维与研磨性耗材。', 'M6×1mm；喷嘴孔径 0.4mm；三件套装' FROM categories WHERE name='打印配件';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'Bambu AMS 多色供料系统', id, 1299.0, 3, '/images/products/bambu-ams.jpg', '四通道自动换色，配合 P1P/X1 实现多色打印。', '兼容 Bambu Lab P1P/X1 系列；支持 4 色同时供料' FROM categories WHERE name='打印配件';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'PEI 双面弹性热床贴膜', id, 89.0, 25, '/images/products/pei-sheet.jpg', '双面 PEI 弹簧钢板，取件轻松，附着力强。', '尺寸 256×256mm；双面可用；适配 P1P' FROM categories WHERE name='打印配件';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'Revopoint MINI 2 手持 3D 扫描仪', id, 3999.0, 2, '/images/products/revopoint-mini.jpg', '0.02mm 精度，彩色扫描，支持人像与小物件。', '精度 0.02mm；扫描速率 10fps；支持 iOS/Windows' FROM categories WHERE name='3D 扫描设备';
INSERT INTO products(name, category_id, price, stock, image_url, description, specifications)
SELECT 'Shining EinScan-SE 桌面扫描仪', id, 6999.0, 1, '/images/products/einscan-se.jpg', '转盘式高精度扫描，适合工业小件逆向建模。', '精度 0.05mm；单幅 200×150mm；配自动转盘' FROM categories WHERE name='3D 扫描设备';
