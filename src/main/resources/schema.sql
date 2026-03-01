
CREATE TABLE IF NOT EXISTS stationery (
                                          id INT AUTO_INCREMENT PRIMARY KEY,
                                          brand VARCHAR(255),
    type VARCHAR(255),
    color VARCHAR(50),
    page_count INT,
    price DOUBLE
    );

CREATE TABLE IF NOT EXISTS iphones (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       name VARCHAR(255),
    price DOUBLE,
    color VARCHAR(50),
    storage INT
    );