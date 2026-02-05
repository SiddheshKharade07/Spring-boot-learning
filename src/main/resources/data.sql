INSERT INTO patient (name, gender, birth_date, email, blood_group)
VALUES
    ('Aarav Sharma', 'MALE', '1990-05-16', 'aarav.sharma@example.com', 'O_POSITIVE'),
    ('Diva Patel', 'FEMALE', '1995-08-20', 'diya.patel@example.com', 'A_POSITIVE'),
    ('Dishant Verma', 'MALE', '1988-03-15', 'dishant.verma@example.com', 'A_POSITIVE'),
    ('Neha Iyer', 'FEMALE', '1992-12-01', 'neha.iyer@example.com', 'AB_POSITIVE'),
    ('Kabir Singh', 'MALE', '1993-07-11', 'kabir.singh@example.com', 'O_POSITIVE');


INSERT INTO doctor (name, email, specialization)
VALUES
    ( 'Dr. Amit Sharma', 'amit@gmail.com', 'Cardiology'),
    ( 'Dr. Neha Patil', 'neha@gmail.com', 'Neurology'),
    ( 'Dr. Priya Deshmukh', 'priya@gmail.com', 'Pediatrics'),
    ( 'Dr. Suresh Joshi', 'suresh@gmail.com', 'Dermatology'),
    ('Dr. Kedar Kharade', 'kedar@gmail.com', 'Orthopedics');

INSERT INTO department (name, head_doctor_id)
VALUES
    ('Cardiology Department', 1),
    ( 'Neurology Department', 2),
    ( 'Orthopedics Department', 5);

INSERT INTO department_doctors (department_id, doctors_id)
VALUES
    -- Cardiology Department
    (1, 1),
    (1, 3),
    (1, 4),

    -- Neurology Department
    (2, 2),
    (2, 3),

    -- Orthopedics Department
    (3, 5),
    (3, 1),
    (3, 4);
