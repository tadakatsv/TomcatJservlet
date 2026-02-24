CREATE TABLE employees (
                           id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           first_name VARCHAR(50) NOT NULL,
                           last_name VARCHAR(50) NOT NULL,
                           position VARCHAR(50) NOT NULL,
                           phone VARCHAR(20) NOT NULL
)