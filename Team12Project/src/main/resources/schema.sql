DROP TABLE IF EXISTS reflections;
DROP TABLE IF EXISTS tasks;

CREATE TABLE tasks (
                       task_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       status VARCHAR(10) NOT NULL DEFAULT 'pending',
                       task_date DATE NOT NULL UNIQUE,
                       task_description VARCHAR(255) NOT NULL

);

CREATE TABLE reflections (
                             reflection_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                             user_id BIGINT NOT NULL,
                             task_id BIGINT NOT NULL,
                             date_written DATE,
                             content TEXT,
                             FOREIGN KEY (task_id) REFERENCES tasks(task_id)
);
