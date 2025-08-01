CREATE TABLE IF NOT EXISTS users (
                                     id SERIAL PRIMARY KEY,
                                     login VARCHAR(50) UNIQUE NOT NULL,
                                     password VARCHAR(255) NOT NULL,
                                     full_name VARCHAR(255) NOT NULL,
                                     date_of_birth DATE NOT NULL,
                                     registration_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     role VARCHAR(20) NOT NULL
);

ALTER TABLE users OWNER TO postgres;

CREATE TABLE IF NOT EXISTS messages (
                                        id SERIAL PRIMARY KEY,
                                        sender_id INT NOT NULL,
                                        receiver_id INT NOT NULL,
                                        text TEXT NOT NULL,
                                        sent_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                        FOREIGN KEY (sender_id) REFERENCES users(id),
                                        FOREIGN KEY (receiver_id) REFERENCES users(id)
);

ALTER TABLE messages OWNER TO postgres;

CREATE INDEX IF NOT EXISTS idx_messages_receiver_id ON messages (receiver_id);
CREATE INDEX IF NOT EXISTS idx_messages_sender_id ON messages (sender_id);