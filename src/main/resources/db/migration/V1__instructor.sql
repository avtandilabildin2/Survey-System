CREATE TABLE instructor (
                            id bigserial PRIMARY KEY ,
                            name VARCHAR(100) NOT NULL,
                            department VARCHAR(100)
);

INSERT INTO instructor (name, department) VALUES
                                              ('Alice Smith', 'Mathematics'),
                                              ('Bob Johnson', 'Physics'),
                                              ('Charlie Brown', 'Computer Science'),
                                              ('Diana Prince', 'Chemistry'),
                                              ('Evan Lee', 'Biology'),
                                              ('Fiona White', 'History'),
                                              ('George King', 'Economics'),
                                              ('Hannah Scott', 'Art'),
                                              ('Ian Wright', 'Philosophy'),
                                              ('Julia Adams', 'Literature');