CREATE DATABASE empdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE empdb;

CREATE TABLE departments(
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(100) NOT NULL
);

CREATE TABLE employees(
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          salary DECIMAL(10,2),
                          department_id INT,
                          FOREIGN KEY (department_id) REFERENCES departments(id)
);

INSERT INTO departments(name) VALUES ('Giám đốc'),('Kế toán'),('Phát triển');
INSERT INTO employees(name,salary,department_id)
VALUES ('Admin',1200,1),('Kế toán A',800,2);
