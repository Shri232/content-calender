CREATE TABLE IF NOT EXISTS Content(
    id SERIAL PRIMARY KEY,
    title VARCHAR(500) NOT NULL,
    description  varchar NOT NULL,
    status varchar(20) NOT NULL,
    content_type varchar(25) NOT NULL,
    date_created TIMESTAMP NOT NULL,
    date_updated TIMESTAMP,
    url VARCHAR(255)
);

INSERT INTO Content(title,desc,status,content_type,date_created)
VALUES ('MY FIRST BLOG','THIS IS MY FIRST BLOG','PUBLISHED','ARTICLE',CURRENT_TIMESTAMP)