DROP TABLE IF EXISTS USERS CASCADE;

CREATE TABLE PEOPLE (
                       ID UUID DEFAULT RANDOM_UUID() NOT NULL,
                       EMAIL VARCHAR(255) NOT NULL UNIQUE,
                       ACTIVE BOOLEAN NOT NULL,
                       GRAVATAR_URL VARCHAR(255) NOT NULL,
                       NAME VARCHAR(100) NOT NULL,
                       PASSWORD VARCHAR(255) NOT NULL,
                       USER_ROLE VARCHAR(5) ARRAY NOT NULL DEFAULT ARRAY['INFO'],
                       PRIMARY KEY (ID)
);