/*
----------------------------------
-       Migration scripts        -
----------------------------------
*/

DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS profiles;
DROP TABLE IF EXISTS profile_schedule_items;
DROP TABLE IF EXISTS scheduled_items;
DROP TABLE IF EXISTS pickup_points;
DROP TABLE IF EXISTS pickups;
DROP TABLE IF EXISTS drones;


-- here goes all of the registered accounts;
CREATE TABLE accounts
(
    adria_id     TINYTEXT PRIMARY KEY,
    account_name VARCHAR(100)
);

-- here goes all of the profiles accordingly to their accounts;
CREATE TABLE profiles
(
    adria_id     TINYTEXT,
    profile_name VARCHAR(100),
    PRIMARY KEY (adria_id, profile_name),
    FOREIGN KEY (adria_id) REFERENCES accounts (adria_id)
);

CREATE TABLE profile_schedule_items
(
    adria_id         TINYTEXT,
    profile_name     VARCHAR(100),
    schedule_item_id TINYTEXT,
    PRIMARY KEY (adria_id, profile_name, schedule_item_id),
    FOREIGN KEY (adria_id, profile_name) REFERENCES profiles (adria_id, profile_name),
    FOREIGN KEY (schedule_item_id) REFERENCES scheduled_items (schedule_item_id)
);

CREATE TABLE scheduled_items
(
    schedule_item_id    TINYTEXT PRIMARY KEY,
    trash_type          VARCHAR(50),
    frequency           VARCHAR(50),
    `day`               VARCHAR(50),
    `time`              TIME,
    last_scheduled_date DATE,
    `disabled`          BOOLEAN
);

CREATE TABLE pickup_points
(
    adria_id          TINYTEXT,
    profile_name      VARCHAR(100),
    pickup_point_name VARCHAR(100),
    location          VARCHAR(255),
    PRIMARY KEY (adria_id, profile_name, pickup_point_name),
    FOREIGN KEY (adria_id, profile_name) REFERENCES profiles (adria_id, profile_name)
);

CREATE TABLE pickups
(
    pickup_id    TINYTEXT PRIMARY KEY,
    adria_id     TINYTEXT,
    profile_name VARCHAR(100),
    drone_id     TINYTEXT,
    `location`   VARCHAR(255),
    date_time    DATETIME,
    trash_type   VARCHAR(50),
    `status`     VARCHAR(50),
    FOREIGN KEY (adria_id, profile_name) REFERENCES profiles (adria_id, profile_name),
    FOREIGN KEY (drone_id) REFERENCES drones (drone_id)
);

CREATE TABLE drones
(
    drone_id          TINYTEXT PRIMARY KEY,
    amount_of_flights INT,
    max_capacity      DECIMAL(10, 2),
    `condition`       VARCHAR(50)
);