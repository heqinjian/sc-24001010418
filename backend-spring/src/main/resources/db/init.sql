CREATE TABLE IF NOT EXISTS users (
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 username VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin UNIQUE NOT NULL,
 password_hash VARCHAR(100) NOT NULL,
 role VARCHAR(10) DEFAULT 'user' NOT NULL CHECK(role IN ('user','admin')),
 created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
CREATE TABLE IF NOT EXISTS categories (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(50) UNIQUE NOT NULL,
 description VARCHAR(255) NOT NULL DEFAULT ''
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
CREATE TABLE IF NOT EXISTS products (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(80) NOT NULL,
 category_id BIGINT NOT NULL, price DECIMAL(10,2) NOT NULL CHECK(price>=0),
 stock INT NOT NULL DEFAULT 0 CHECK(stock>=0), image_url TEXT NOT NULL,
 description TEXT NOT NULL, specifications TEXT NOT NULL,
 status VARCHAR(16) NOT NULL DEFAULT 'on_sale' CHECK(status IN ('on_sale','off_shelf')),
 created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 INDEX idx_products_category(category_id), INDEX idx_products_status(status),
 FOREIGN KEY(category_id) REFERENCES categories(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
CREATE TABLE IF NOT EXISTS orders (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, order_no VARCHAR(32) NOT NULL UNIQUE,
 user_id BIGINT NOT NULL, total_amount DECIMAL(20,2) NOT NULL CHECK(total_amount>=0),
 status VARCHAR(16) NOT NULL DEFAULT 'pending' CHECK(status IN ('pending','paid','shipped','completed','cancelled')),
 recipient TEXT NOT NULL, phone VARCHAR(20) NOT NULL, address TEXT NOT NULL,
 created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, INDEX idx_orders_user(user_id),
 FOREIGN KEY(user_id) REFERENCES users(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
CREATE TABLE IF NOT EXISTS order_items (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, order_id BIGINT NOT NULL, product_id BIGINT NOT NULL,
 product_name VARCHAR(80) NOT NULL, unit_price DECIMAL(10,2) NOT NULL CHECK(unit_price>=0),
 quantity INT NOT NULL CHECK(quantity>0), subtotal DECIMAL(20,2) NOT NULL CHECK(subtotal>=0),
 INDEX idx_order_items_order(order_id), FOREIGN KEY(order_id) REFERENCES orders(id),
 FOREIGN KEY(product_id) REFERENCES products(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
