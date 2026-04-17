CREATE TABLE survey (
                        id bigserial PRIMARY KEY ,
                        title VARCHAR(255) NOT NULL,
                        description VARCHAR(255),
                        is_active BOOLEAN,
                        deadline varchar(50),
                        question_ids BIGINT
);

INSERT INTO survey (title, description, is_active, deadline) VALUES
                                                                               ('Course Feedback 1', 'Survey for course 1', TRUE, '2026-05-01 23:59:59'),
                                                                               ('Course Feedback 2', 'Survey for course 2', TRUE, '2026-05-02 23:59:59'),
                                                                               ('Course Feedback 3', 'Survey for course 3', TRUE, '2026-05-03 23:59:59'),
                                                                               ('Course Feedback 4', 'Survey for course 4', TRUE, '2026-05-04 23:59:59'),
                                                                               ('Course Feedback 5', 'Survey for course 5', TRUE, '2026-05-05 23:59:59'),
                                                                               ('Course Feedback 6', 'Survey for course 6', TRUE, '2026-05-06 23:59:59'),
                                                                               ('Course Feedback 7', 'Survey for course 7', TRUE, '2026-05-07 23:59:59'),
                                                                               ('Course Feedback 8', 'Survey for course 8', TRUE, '2026-05-08 23:59:59'),
                                                                               ('Course Feedback 9', 'Survey for course 9', TRUE, '2026-05-09 23:59:59'),
                                                                               ('Course Feedback 10', 'Survey for course 10', TRUE, '2026-05-10 23:59:59');