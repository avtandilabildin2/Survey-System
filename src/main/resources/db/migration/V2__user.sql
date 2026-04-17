CREATE TABLE user_entity (
                             id bigserial PRIMARY KEY ,
                             email VARCHAR(255) NOT NULL,
                             password VARCHAR(255) NOT NULL,
                             role VARCHAR(20) NOT NULL
);

INSERT INTO user_entity (email, password, role) VALUES
                                                    ('user1@example.com', 'pass1', 'STUDENT'),
                                                    ('user2@example.com', 'pass2', 'STUDENT'),
                                                    ('user3@example.com', 'pass3', 'INSTRUCTOR'),
                                                    ('user4@example.com', 'pass4', 'STUDENT'),
                                                    ('user5@example.com', 'pass5', 'INSTRUCTOR'),
                                                    ('user6@example.com', 'pass6', 'STUDENT'),
                                                    ('user7@example.com', 'pass7', 'STUDENT'),
                                                    ('user8@example.com', 'pass8', 'STUDENT'),
                                                    ('user9@example.com', 'pass9', 'INSTRUCTOR'),
                                                    ('user10@example.com', 'pass10', 'STUDENT');