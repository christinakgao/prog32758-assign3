DROP TABLE IF EXISTS Review;
DROP TABLE IF EXISTS Users;
DROP TABLE IF EXISTS Book;

CREATE TABLE Book (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    title    VARCHAR(50) NOT NULL,
    authors  VARCHAR(50) NOT NULL
);

CREATE TABLE Review (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    book_id  INT NOT NULL,
    review   VARCHAR(500),
    CONSTRAINT fk_review_book FOREIGN KEY (book_id) REFERENCES Book(id)
);

CREATE TABLE Users (
    id                       INT PRIMARY KEY AUTO_INCREMENT,
    username                 VARCHAR(50) NOT NULL UNIQUE,
    password                 VARCHAR(255) NOT NULL,
    enabled                  BOOLEAN NOT NULL DEFAULT TRUE,
    role                     VARCHAR(50) NOT NULL DEFAULT 'ROLE_USER',
    account_non_expired      BOOLEAN NOT NULL DEFAULT TRUE,
    account_non_locked       BOOLEAN NOT NULL DEFAULT TRUE,
    credentials_non_expired  BOOLEAN NOT NULL DEFAULT TRUE
);
