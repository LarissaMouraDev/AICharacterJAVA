CREATE TABLE character (
    id SERIAL PRIMARY KEY,
    name VARCHAR(40) NOT NULL,
    species VARCHAR(20) NOT NULL,
    starting_level INT NOT NULL CHECK (starting_level BETWEEN 1 AND 100),
    special_ability VARCHAR(60) NOT NULL,
    bio VARCHAR(280),
    creation_date DATE NOT NULL CHECK (creation_date <= CURRENT_DATE)
);
