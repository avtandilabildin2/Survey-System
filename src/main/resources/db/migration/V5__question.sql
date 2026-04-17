CREATE TABLE question (
                          id bigserial PRIMARY KEY ,
                          survey_id BIGINT NOT NULL,
                          text VARCHAR(255) NOT NULL,
                          type VARCHAR(20) NOT NULL,
                          subject_id BIGINT,
                          CONSTRAINT fk_question_survey FOREIGN KEY (survey_id) REFERENCES survey(id),
                          CONSTRAINT fk_question_subject FOREIGN KEY (subject_id) REFERENCES subject(id)
);

INSERT INTO question (survey_id, text, type, subject_id) VALUES
                                                             (1, 'How do you rate the course content?', 'RATING', 1),
                                                             (1, 'How do you rate the instructor?', 'RATING', 1),
                                                             (1, 'What did you like most?', 'TEXT', 1),
                                                             (1, 'What can be improved?', 'TEXT', 1),
                                                             (2, 'How was the pacing of the course?', 'RATING', 2),
                                                             (2, 'Was the material clear?', 'RATING', 2),
                                                             (2, 'Comments on the course structure?', 'TEXT', 2),
                                                             (2, 'Suggestions for improvement?', 'TEXT', 2),
                                                             (3, 'Rate the overall experience', 'RATING', 3),
                                                             (3, 'Additional feedback', 'TEXT', 3);