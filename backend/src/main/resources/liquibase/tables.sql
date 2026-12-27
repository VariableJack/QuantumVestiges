--liquibase formatted sql
--changeset VariableJack:1-tables splitStatements:true endDelimiter:;
CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(64) NOT NULL UNIQUE,
  stripe_customer_id VARCHAR(255) UNIQUE,
  account_status ENUM('ACTIVE', 'SUSPENDED', 'BANNED') DEFAULT 'ACTIVE'
);
CREATE TABLE IF NOT EXISTS account_action_time (
  user_id BIGINT UNSIGNED NOT NULL,
  account_action ENUM('SUSPEND', 'BAN') NOT NULL,
  reason VARCHAR(256) NOT NULL DEFAULT 'No reason provided',
  start_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  end_time TIMESTAMP NOT NULL,
  CONSTRAINT fk_aat_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS notification_types (
  notification_type_id INT AUTO_INCREMENT PRIMARY KEY,
  notification_type VARCHAR(64) NOT NULL UNIQUE,
  frequency enum('WEEKLY', 'MONTHLY', 'CUSTOM') NOT NULL,
  email_template VARCHAR(64) NOT NULL UNIQUE
);
CREATE TABLE IF NOT EXISTS user_notification_preferences (
  user_id BIGINT UNSIGNED NOT NULL,
  notification_type_id INT NOT NULL ,
  is_enabled BOOLEAN NOT NULL DEFAULT false,
  last_update_time TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_unp_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE CASCADE,
  CONSTRAINT fk_unp_notification_type_id FOREIGN KEY (notification_type_id)
    REFERENCES notification_types(notification_type_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS user_notification_preferences_cl (
  change_log_id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
  user_id BIGINT UNSIGNED NOT NULL,
  notification_type_id INT NOT NULL,
  old_is_enabled boolean,
  new_is_enabled boolean,
  change_action enum('INSERT', 'UPDATE', 'DELETE') NOT NULL,
  change_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX user_id_index (user_id),
  INDEX notification_type_id_index (notification_type_id),
  CONSTRAINT fk_unpc_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE CASCADE,
  CONSTRAINT fk_unpc_notification_type_id FOREIGN KEY (notification_type_id)
    REFERENCES notification_types(notification_type_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS franchises (
  franchise_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  franchise_name VARCHAR(32) NOT NULL UNIQUE,
  description VARCHAR(4096) NOT NULL DEFAULT '',
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  owner BIGINT UNSIGNED NOT NULL,
  last_update_time TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_f_owner FOREIGN KEY (owner)
    REFERENCES users(user_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS products (
  product_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  product_name VARCHAR(64) NOT NULL UNIQUE,
  parent_product_id BIGINT UNSIGNED DEFAULT NULL,
  product_type VARCHAR(16) NOT NULL,
  franchise_id BIGINT NOT NULL,
  franchise_name VARCHAR(32) NOT NULL,
  description VARCHAR(4096) NOT NULL DEFAULT '',
  thumbnail VARCHAR(64) NOT NULL DEFAULT '',
  assets VARCHAR(1024) NOT NULL DEFAULT '',
  price INT NOT NULL check (price >= 0),
  release_date TIMESTAMP DEFAULT NULL,
  release_state ENUM('DEVELOPMENT', 'RELEASE') DEFAULT 'DEVELOPMENT',
  owner BIGINT UNSIGNED NOT NULL,
  last_update_time TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  INDEX parent_product_id_index (parent_product_id),
  CONSTRAINT fk_p_product_id FOREIGN KEY (parent_product_id)
    REFERENCES products(product_id) ON DELETE RESTRICT,
  CONSTRAINT fk_p_franchise_id FOREIGN KEY (franchise_id)
    REFERENCES franchises(franchise_id) ON DELETE RESTRICT,
  CONSTRAINT fk_p_franchise_name FOREIGN KEY (franchise_name)
    REFERENCES franchises(franchise_name) ON DELETE RESTRICT,
  CONSTRAINT fk_p_owner FOREIGN KEY (owner)
    REFERENCES users(user_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS release_schedule (
  product_id BIGINT UNSIGNED PRIMARY KEY UNIQUE,
  release_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_rs_product_id FOREIGN KEY (product_id)
    REFERENCES products(product_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS user_subscriptions (
  user_subscription_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT UNSIGNED NOT NULL,
  product_id BIGINT UNSIGNED NOT NULL,
  subscription_start_date TIMESTAMP NOT NULL,
  subscription_end_date TIMESTAMP NOT NULL,
  billing_period ENUM('1-MONTH', '3-MONTH', '6-MONTH', '12-MONTH') NOT NULL,
  auto_renewal BOOLEAN NOT NULL,
  INDEX user_id_index (user_id),
  INDEX product_id_index (product_id),
  CONSTRAINT fk_us_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE CASCADE,
  CONSTRAINT fk_us_product_id FOREIGN KEY (product_id)
    REFERENCES products(product_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS user_subscriptions_cl (
  change_log_id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
  user_subscription_id BIGINT UNSIGNED NOT NULL,
  product_id BIGINT UNSIGNED NOT NULL,
  subscription_start_date TIMESTAMP NOT NULL,
  subscription_end_date TIMESTAMP NOT NULL,
  billing_period ENUM('1-MONTH', '3-MONTH', '6-MONTH', '12-MONTH') NOT NULL,
  auto_renewal BOOLEAN NOT NULL,
  change_action ENUM('INSERT', 'UPDATE', 'DELETE') NOT NULL,
  change_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX user_subscription_id_index (user_subscription_id),
  INDEX product_id_index (product_id)
);
CREATE TABLE IF NOT EXISTS orders (
  order_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT UNSIGNED NOT NULL,
  order_status ENUM('PENDING', 'COMPLETED', 'REFUNDED') NOT NULL DEFAULT 'PENDING',
  total_purchase_price INT,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  checkout_time TIMESTAMP,
  refund_time TIMESTAMP,
  INDEX user_id_index (user_id),
  INDEX order_status_index (order_status),
  CONSTRAINT fk_o_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS orders_cl (
  change_log_id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
  order_id BIGINT UNSIGNED NOT NULL,
  old_order_status ENUM('PENDING', 'COMPLETED', 'REFUNDED'),
  new_order_status ENUM('PENDING', 'COMPLETED', 'REFUNDED'),
  total_purchase_price INT,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  checkout_time TIMESTAMP,
  refund_time TIMESTAMP,
  change_action ENUM('INSERT', 'UPDATE', 'DELETE') NOT NULL,
  change_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX order_id_index (order_id)
);
CREATE TABLE IF NOT EXISTS order_items (
  order_item_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  order_id BIGINT UNSIGNED NOT NULL,
  product_id BIGINT UNSIGNED NOT NULL,
  purchase_price INT NOT NULL check (purchase_price >= 0),
  quantity INT NOT NULL DEFAULT 1,
  INDEX order_id_index (order_id),
  CONSTRAINT fk_oi_order_id FOREIGN KEY (order_id)
    REFERENCES orders(order_id) ON DELETE CASCADE,
  CONSTRAINT fk_oi_product_id FOREIGN KEY (product_id)
    REFERENCES products(product_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS support_requests (
  thread_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(64) NOT NULL,
  description VARCHAR(1024) NOT NULL,
  user_id BIGINT UNSIGNED NOT NULL,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_update_time TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  last_update_by BIGINT UNSIGNED,
  status ENUM ('OPEN', 'CLOSED') DEFAULT 'OPEN',
  INDEX user_id_index (user_id),
  INDEX last_update_by_index (last_update_by),
  CONSTRAINT fk_sr_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE CASCADE,
  CONSTRAINT fk_sr_last_update_by FOREIGN KEY (last_update_by)
    REFERENCES users(user_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS support_request_comments (
  comment_id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL PRIMARY KEY,
  thread_id BIGINT UNSIGNED NOT NULL,
  comment VARCHAR(256) NOT NULL,
  user_id BIGINT UNSIGNED,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX user_id_index (user_id),
  INDEX thread_id_index (thread_id),
  CONSTRAINT fk_src_thread_id FOREIGN KEY (thread_id)
    REFERENCES support_requests(thread_id) ON DELETE RESTRICT,
  CONSTRAINT fk_src_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS bug_reports (
  thread_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(64) NOT NULL,
  description VARCHAR(1024) NOT NULL,
  user_id BIGINT UNSIGNED NOT NULL,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_update_time TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  last_update_by BIGINT UNSIGNED,
  status ENUM ('OPEN', 'CLOSED') DEFAULT 'OPEN',
  INDEX user_id_index (user_id),
  INDEX last_update_by_index (last_update_by),
  CONSTRAINT fk_br_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE RESTRICT,
  CONSTRAINT fk_br_last_update_by FOREIGN KEY (last_update_by)
    REFERENCES users(user_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS bug_report_comments (
  comment_id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL PRIMARY KEY,
  thread_id BIGINT UNSIGNED NOT NULL,
  comment VARCHAR(256) NOT NULL,
  user_id BIGINT UNSIGNED NOT NULL,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX user_id_index (user_id),
  INDEX thread_id_index (thread_id),
  CONSTRAINT fk_brc_thread_id FOREIGN KEY (thread_id)
    REFERENCES bug_reports(thread_id) ON DELETE RESTRICT,
  CONSTRAINT fk_brc_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS discussions (
  thread_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(64) NOT NULL,
  description VARCHAR(1024) NOT NULL,
  user_id BIGINT UNSIGNED NOT NULL,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_update_time TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  last_update_by BIGINT UNSIGNED,
  status ENUM ('OPEN', 'CLOSED') DEFAULT 'OPEN',
  INDEX user_id_index (user_id),
  INDEX last_update_by_index (last_update_by),
  CONSTRAINT fk_d_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE RESTRICT,
  CONSTRAINT fk_d_last_update_by FOREIGN KEY (last_update_by)
    REFERENCES users(user_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS discussion_thread_comments (
  comment_id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL PRIMARY KEY,
  thread_id BIGINT UNSIGNED NOT NULL,
  comment VARCHAR(256) NOT NULL,
  user_id BIGINT UNSIGNED NOT NULL,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX user_id_index (user_id),
  INDEX thread_id_index (thread_id),
  CONSTRAINT fk_dtc_thread_id FOREIGN KEY (thread_id)
    REFERENCES discussions(thread_id) ON DELETE RESTRICT,
  CONSTRAINT fk_dtc_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS feedback (
  feedback_id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
  product_id BIGINT UNSIGNED NOT NULL,
  title VARCHAR(64) NOT NULL,
  description VARCHAR(1024) NOT NULL,
  user_id BIGINT UNSIGNED NOT NULL,
  create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX user_id_index (user_id),
  INDEX product_id_index (product_id),
  CONSTRAINT fk_f_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE RESTRICT,
  CONSTRAINT fk_f_product_id FOREIGN KEY (product_id)
    REFERENCES products(product_id) ON DELETE RESTRICT
);
CREATE TABLE IF NOT EXISTS purchased_items (
  user_id BIGINT UNSIGNED NOT NULL,
  product_id BIGINT UNSIGNED NOT NULL,
  INDEX user_id_index (user_id),
  INDEX product_id_index (product_id),
  CONSTRAINT fk_pi_user_id FOREIGN KEY (user_id)
    REFERENCES users(user_id) ON DELETE RESTRICT,
  CONSTRAINT fk_pi_product_id FOREIGN KEY (product_id)
    REFERENCES products(product_id) ON DELETE RESTRICT
);
--rollback DROP TABLE users; DROP TABLE account_action_time; DROP TABLE notification_types; DROP TABLE user_notification_preferences; DROP TABLE user_notification_preferences_cl; DROP TABLE franchises; DROP TABLE products; DROP TABLE user_subscriptions; DROP TABLE user_subscriptions_cl; DROP TABLE orders; DROP TABLE orders_cl; DROP TABLE order_items; DROP TABLE support_requests; DROP TABLE support_request_comments; DROP TABLE bug_reports; DROP TABLE bug_report_comments; DROP TABLE discussions; DROP TABLE discussion_thread_comments; DROP TABLE feedback; DROP TABLE purchased_items;