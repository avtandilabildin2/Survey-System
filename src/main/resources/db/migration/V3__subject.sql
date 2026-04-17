CREATE TABLE subject (
                         id bigserial PRIMARY KEY ,
                         name VARCHAR(100) NOT NULL,
                         instructor_id BIGINT,
                         CONSTRAINT fk_subject_instructor FOREIGN KEY (instructor_id) REFERENCES instructor(id)
);

INSERT INTO subject (name, instructor_id) VALUES
                                              ('Algebra', 1),
                                              ('Physics 101', 2),
                                              ('Java Programming', 3),
                                              ('Organic Chemistry', 4),
                                              ('Biology Basics', 5),
                                              ('World History', 6),
                                              ('Microeconomics', 7),
                                              ('Art Appreciation', 8),
                                              ('Ethics', 9),
                                              ('English Literature', 10);