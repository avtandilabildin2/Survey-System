CREATE TABLE comment (
                         id bigserial PRIMARY KEY ,
                         instructor_id BIGINT NOT NULL,
                         text VARCHAR(255),
                         CONSTRAINT fk_comment_instructor FOREIGN KEY (instructor_id) REFERENCES instructor(id)
);

INSERT INTO comment (instructor_id, text) VALUES
                                              (1, 'Excellent instructor.'),
                                              (2, 'Very clear explanations.'),
                                              (3, 'Helpful and patient.'),
                                              (4, 'Could be more interactive.'),
                                              (5, 'Good communication.'),
                                              (6, 'Needs improvement in pacing.'),
                                              (7, 'Very knowledgeable.'),
                                              (8, 'Friendly and approachable.'),
                                              (9, 'Inspiring lectures.'),
                                              (10, 'Great feedback on assignments.');