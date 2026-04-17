CREATE TABLE answer (
                        id bigserial PRIMARY KEY ,
                        question_id BIGINT NOT NULL,
                        user_id BIGINT NOT NULL,
                        answer_value VARCHAR(255),
                        CONSTRAINT fk_answer_question FOREIGN KEY (question_id) REFERENCES question(id),
                        CONSTRAINT fk_answer_user FOREIGN KEY (user_id) REFERENCES user_entity(id)
);


INSERT INTO answer (question_id, user_id, answer_value) VALUES
                                                            (1, 1, '5'),
                                                            (2, 2, '4'),
                                                            (3, 1, 'I liked the examples.'),
                                                            (4, 3, 'More practical exercises needed.'),
                                                            (5, 4, '3'),
                                                            (6, 5, '5'),
                                                            (7, 6, 'Good structure.'),
                                                            (8, 7, 'Too fast.'),
                                                            (9, 8, '4'),
                                                            (10, 9, 'Interesting course.');