DROP DATABASE IF EXISTS comic_books;
CREATE DATABASE comic_books;
USE comic_books;

CREATE TABLE author (
  id_author INT AUTO_INCREMENT PRIMARY KEY,
  author_name VARCHAR(255),
  date_birth DATE,
  phone_number VARCHAR(20),
  address VARCHAR(255),
  salary DECIMAL(10,2),
  age INT
);

CREATE TABLE franchises (
  id_franchises INT AUTO_INCREMENT PRIMARY KEY,
  franchises_name VARCHAR(255),
  headquarters VARCHAR(255),
  budget DECIMAL(10,2),
  date_foundation DATE,
  id_author INT,
  average_rating Decimal(10,2) DEFAULT 0.0
);

CREATE TABLE comics (
  id_comic INT AUTO_INCREMENT PRIMARY KEY,
  id_author INT,
  id_franchises INT,
  comic_name VARCHAR(255),
  rating DECIMAL(3, 1),
  price DECIMAL(10, 2),
  stock INT,
  points INT,
  short_description VARCHAR(255),
  FOREIGN KEY (id_author) REFERENCES author (id_author) ON UPDATE CASCADE,
  FOREIGN KEY (id_franchises) REFERENCES franchises (id_franchises) ON UPDATE CASCADE
);

CREATE TABLE clients (
  id_client INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255),
  password VARCHAR(255),
  age INT,
  phone_number VARCHAR(20),
  fidelity_points INT DEFAULT NULL, 
  address VARCHAR(255)
);
  
CREATE TABLE order_statuses (
  order_status_id tinyint(4) NOT NULL,
  status_name varchar(50) NOT NULL,
  PRIMARY KEY (order_status_id)
);
  
CREATE TABLE orders (
  id_order INT PRIMARY KEY AUTO_INCREMENT,
  id_client INT,
  order_date DATE DEFAULT (current_date()),
  shipping_address VARCHAR(255),
  payment_method VARCHAR(50),
  order_status tinyint(4) DEFAULT '1',
  shipping_method VARCHAR(50) DEFAULT 'Standard',
  points_won INT NOT NULL DEFAULT 0,
  final_price DECIMAL(10, 2) NOT NULL DEFAULT '0.00',
  discount enum('Yes', 'No') DEFAULT 'No',
  FOREIGN KEY (id_client) REFERENCES clients (id_client),
  FOREIGN KEY (order_status) REFERENCES order_statuses (order_status_id)
);

CREATE TABLE order_items (
	id_order INT,
    id_comic INT,
    quantity INT NOT NULL,
    total_price DECIMAL(10,2) NOT NULL DEFAULT '0.00',
    PRIMARY KEY (id_order, id_comic),
    FOREIGN KEY (id_order) REFERENCES orders (id_order),
	FOREIGN KEY (id_comic) REFERENCES comics (id_comic) ON DELETE CASCADE
);


