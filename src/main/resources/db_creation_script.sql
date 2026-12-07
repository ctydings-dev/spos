DROP DATABASE IF EXISTS scuba2;
CREATE DATABASE scuba2;
USE scuba2;
CREATE TABLE log(id VARCHAR(16) PRIMARY KEY NOT NULL, line INTEGER NOT NULL UNIQUE AUTO_INCREMENT, time TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL, user VARCHAR(16), type VARCHAR(16), message VARCHAR(64), row VARCHAR(16));

CREATE TABLE system_message(id VARCHAR(16) PRIMARY KEY NOT NULL, category VARCHAR(16), user VARCHAR(16) NOT NULL, time TIMESTAMP DEFAULT CURRENT_TIMESTAMP, message VARCHAR(128), cleared BOOL, log_entry VARCHAR(16) );
CREATE TABLE country(id VARCHAR(16) PRIMARY KEY NOT NULL, name VARCHAR(32), code VARCHAR(10));
CREATE TABLE state(id VARCHAR(16) PRIMARY KEY NOT NULL, name VARCHAR(32), code VARCHAR(10), country VARCHAR(16));
CREATE TABLE user(id VARCHAR(16) PRIMARY KEY NOT NULL, name VARCHAR(32), active BOOL);
CREATE TABLE customer(id VARCHAR(16) PRIMARY KEY NOT NULL, code VARCHAR(16) UNIQUE NOT NULL, first_name VARCHAR(32), middle_name VARCHAR(32), last_name VARCHAR(32), active BOOL);

CREATE TABLE sku(id VARCHAR(16) PRIMARY KEY NOT NULL, sku VARCHAR(32) NOT NULL UNIQUE, upc VARCHAR(32), description VARCHAR(64), mfg_code VARCHAR(32), countable BOOL, active BOOL);
CREATE TABLE sku_description(id VARCHAR(16) PRIMARY KEY NOT NULL, sku VARCHAR(16) NOT NULL, description VARCHAR(12), value VARCHAR(32));
CREATE TABLE sku_price(id VARCHAR(16) PRIMARY KEY NOT NULL, sku VARCHAR(16) NOT NULL, price DOUBLE, active BOOL, description VARCHAR(64));

CREATE TABLE inventory(id VARCHAR(16) PRIMARY KEY NOT NULL, customer VARCHAR(16) , code VARCHAR(32) , description VARCHAR(64), active BOOL,  mfg BOOL, inventory_order INTEGER);
CREATE TABLE inventory_qty(id INTEGER PRIMARY KEY NOT NULL AUTO_INCREMENT, inventory VARCHAR(16), sku VARCHAR(16), qty INTEGER);
CREATE TABLE inventory_action(id VARCHAR(16) PRIMARY KEY NOT NULL, sku_price VARCHAR(16), source VARCHAR(16), destination VARCHAR(16), qty INTEGER, action_type VARCHAR(16), time TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL, adjustment DOUBLE);
CREATE TABLE inventory_price(id VARCHAR(16) PRIMARY KEY NOT NULL, inventory VARCHAR(16), sku_price VARCHAR(16));

CREATE TABLE payment(id VARCHAR(16) PRIMARY KEY NOT NULL, customer VARCHAR(16), payment_type VARCHAR(16), total DOUBLE, is_due BOOL, due DATETIME, active BOOL, hash VARCHAR(32));

CREATE TABLE payment_adjustment(id VARCHAR(16) PRIMARY KEY NOT NULL, payment VARCHAR(16), time DATETIME, adjustment double, adjustment_type VARCHAR(16));

CREATE TABLE sale(id VARCHAR(16) PRIMARY KEY NOT NULL,buyer VARCHAR(16),seller VARCHAR(16), code VARCHAR(64) UNIQUE, name VARCHAR(32), time TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL, notes VARCHAR(64), cash DOUBLE, total DOUBLE, status VARCHAR(16), active bool);


CREATE TABLE sale_payment(id VARCHAR(16) PRIMARY KEY NOT NULL, sale VARCHAR(16), payment VARCHAR(16), amount DOUBLE);


CREATE TABLE sale_item(id VARCHAR(16) PRIMARY KEY NOT NULL, sale VARCHAR(16) NOT NULL, inventory_action VARCHAR(16) NOT NULL, include_price BOOL);



CREATE VIEW inventory_price_vw AS SELECT cust.code AS customer_code, inv.code AS inventory_name,sk.sku, sp.price AS price, sp.description  FROM inventory_price AS ip INNER JOIN sku_price AS sp ON ip.sku_price = sp.id INNER JOIN sku as sk ON sp.sku = sk.id INNER JOIN inventory AS inv ON ip.inventory = inv.id INNER JOIN customer AS cust ON inv.customer = cust.id ;

CREATE VIEW inventory_vw AS SELECT cust.code AS customer_code, inv.code AS inventory_name, sk.sku, invq.qty FROM inventory_qty as invq INNER JOIN sku AS sk ON invq.sku = sk.id INNER JOIN inventory as inv ON invq.inventory = inv.id INNER JOIN customer AS cust ON inv.customer = cust.id;


CREATE VIEW sale_vw AS select  sl.code, sl.name, sl.time, cust.code AS customer_code, cust.first_name, cust.last_name, sl.total, sl.status, sl.notes FROM sale AS sl INNER JOIN customer AS cust ON sl.buyer = cust.id;

CREATE VIEW sale_item_vw AS SELECT sl.code,bcust.code AS buyer, sk.sku, iva.qty, sp.price,
                                   iva.adjustment, si.include_price, invd.code AS destination, invs.code AS source
                            FROM sale_item AS si INNER JOIN inventory_action AS iva ON si.inventory_action = iva.id
                                                 INNER JOIN sale AS sl ON si.sale = sl.id INNER JOIN customer AS bcust ON sl.buyer = bcust.id
                                                 INNER JOIN sku_price AS sp ON iva.sku_price = sp.id INNER JOIN sku as sk ON sp.sku = sk.id
                                                 INNER JOIN inventory AS invd ON iva.destination = invd.id LEFT JOIN inventory AS invs ON iva.source = invs.id;