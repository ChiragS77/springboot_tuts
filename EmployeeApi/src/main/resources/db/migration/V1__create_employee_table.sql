CREATE TABLE employee (
                          id         BIGINT AUTO_INCREMENT PRIMARY KEY,
                          name       VARCHAR(100) NOT NULL,
                          email      VARCHAR(150) NOT NULL UNIQUE,
                          department VARCHAR(50)  NOT NULL
);

INSERT INTO employee (name, email, department) VALUES
                                                   ('Asha',  'asha@example.com',  'IT'),
                                                   ('Ravi',  'ravi@example.com',  'HR'),
                                                   ('Meena', 'meena@example.com', 'Finance'),
                                                   ('Arjun', 'arjun@example.com', 'IT'),
                                                   ('Divya', 'divya@example.com', 'Sales'),
                                                   ('Kiran', 'kiran@example.com', 'IT'),
                                                   ('Neha',  'neha@example.com',  'HR');