CREATE TABLE rating (
                        id bigserial PRIMARY KEY ,
                        instructor_id BIGINT NOT NULL,
                        score bigint,
                        CONSTRAINT fk_rating_instructor FOREIGN KEY (instructor_id) REFERENCES instructor(id)
);

INSERT INTO rating (instructor_id, score) VALUES
                                              (1, 5),
                                              (2, 4),
                                              (3, 5),
                                              (4, 3),
                                              (5, 4),
                                              (6, 5),
                                              (7, 3),
                                              (8, 4),
                                              (9, 5),
                                              (10, 4);