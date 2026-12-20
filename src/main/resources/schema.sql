CREATE TABLE property_type (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL
);

CREATE TABLE agent (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(100) NOT NULL,
  phone VARCHAR(30) NOT NULL
);

CREATE TABLE property (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(200) NOT NULL,
  address VARCHAR(255) NOT NULL,
  city VARCHAR(100) NOT NULL,
  price DECIMAL(12,2) NOT NULL,
  area DOUBLE NOT NULL,
  rooms INT NOT NULL,
  status VARCHAR(20) NOT NULL,
  type_id BIGINT NOT NULL,
  agent_id BIGINT NOT NULL,
  FOREIGN KEY (type_id) REFERENCES property_type(id),
  FOREIGN KEY (agent_id) REFERENCES agent(id)
);

CREATE TABLE customer (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE favorite (
  customer_id BIGINT NOT NULL,
  property_id BIGINT NOT NULL,
  PRIMARY KEY (customer_id, property_id),
  FOREIGN KEY (customer_id) REFERENCES customer(id),
  FOREIGN KEY (property_id) REFERENCES property(id)
);

CREATE TABLE viewing_request (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  customer_id BIGINT NOT NULL,
  property_id BIGINT NOT NULL,
  preferred_date DATE NOT NULL,
  status VARCHAR(20) NOT NULL,
  FOREIGN KEY (customer_id) REFERENCES customer(id),
  FOREIGN KEY (property_id) REFERENCES property(id)
);
