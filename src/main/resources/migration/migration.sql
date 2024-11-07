/*
----------------------------------
-       Migration scripts        -
----------------------------------
*/

DROP TABLE IF EXISTS `users`;
DROP TABLE IF EXISTS `subscriptions`;
DROP TABLE IF EXISTS `drones`;
DROP TABLE IF EXISTS `pickups`;
DROP TABLE IF EXISTS `schedule_items`;

CREATE TABLE `users`
(
    user_id         TINYTEXT PRIMARY KEY,
    name            VARCHAR NOT NULL,
    subscription_id VARCHAR,
    FOREIGN KEY (subscription_id) REFERENCES subscriptions (subscription_id)
);

CREATE TABLE `subscriptions`
(
    subscription_id TINYTEXT PRIMARY KEY,
    start_date      DATE NOT NULL,
    end_date        DATE NOT NULL,
    price           REAL NOT NULL
);

CREATE TABLE `drones`
(
    drone_id            TINYTEXT PRIMARY KEY,
    amount_of_flights   INTEGER DEFAULT 0,
    max_capacity        REAL    NOT NULL,
    current_location_id VARCHAR,
    status              VARCHAR NOT NULL
);

CREATE TABLE `pickups`
(
    pickup_id          TINYTEXT PRIMARY KEY,
    drone_id           TINYTEXT NOT NULL,
    pickup_time        DATETIME NOT NULL,
    pickup_location_id VARCHAR  NOT NULL,
    user_id            VARCHAR  NOT NULL,
    trash_type         VARCHAR  NOT NULL,
    status             VARCHAR  NOT NULL,
    FOREIGN KEY (drone_id) REFERENCES drones (drone_id),
    FOREIGN KEY (user_id) REFERENCES users (user_id)
);

CREATE TABLE `schedule_items`
(
    schedule_id         TINYTEXT PRIMARY KEY,
    user_id             VARCHAR NOT NULL,
    trash_type          VARCHAR NOT NULL,
    frequency           VARCHAR NOT NULL,
    schedule_date_id    VARCHAR NOT NULL,
    last_scheduled_date DATE,
    FOREIGN KEY (user_id) REFERENCES users (user_id)
);