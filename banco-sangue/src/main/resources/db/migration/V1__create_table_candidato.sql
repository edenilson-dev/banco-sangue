
CREATE TABLE candidato (
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(100),
 sexo VARCHAR(10),
 idade INT,
 altura DOUBLE,
 peso DOUBLE,
 estado VARCHAR(2),
 tipo_sanguineo VARCHAR(3)
);