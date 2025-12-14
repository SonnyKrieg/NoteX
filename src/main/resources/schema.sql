CREATE TABLE note (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title varchar(50) NOT NULL UNIQUE,
    content varchar(2000) NOT NULL
);