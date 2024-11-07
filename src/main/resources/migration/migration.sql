/*
----------------------------------
-       Migration scripts        -
----------------------------------
*/

DROP TABLE IF EXISTS `Users`;
DROP TABLE IF EXISTS `Subscriptions`;
DROP TABLE IF EXISTS `Drones`;
DROP TABLE IF EXISTS `Pickups`;
DROP TABLE IF EXISTS `ScheduleItems`;

CREATE TABLE `Users`
(
    userId         TINYTEXT PRIMARY KEY,
    name           VARCHAR NOT NULL,
    subscriptionId VARCHAR,
    FOREIGN KEY (subscriptionId) REFERENCES Subscriptions (subscriptionId)
);

CREATE TABLE `Subscriptions`
(
    subscriptionId TINYTEXT PRIMARY KEY,
    startDate      DATE NOT NULL,
    endDate        DATE NOT NULL,
    price           REAL NOT NULL
);

CREATE TABLE `Drones`
(
    droneId           TINYTEXT PRIMARY KEY,
    amountOfFlights   INTEGER DEFAULT 0,
    maxCapacity       REAL    NOT NULL,
    currentLocationId VARCHAR,
    status            VARCHAR NOT NULL
);

CREATE TABLE `Pickups`
(
    pickupId         TINYTEXT PRIMARY KEY,
    droneId          TINYTEXT  NOT NULL,
    pickupTime       DATETIME NOT NULL,
    pickupLocationId VARCHAR  NOT NULL,
    userId           VARCHAR  NOT NULL,
    trashType        VARCHAR  NOT NULL,
    status           VARCHAR  NOT NULL,
    FOREIGN KEY (droneId) REFERENCES Drones (droneId),
    FOREIGN KEY (userId) REFERENCES `Users` (userId)
);

CREATE TABLE `ScheduleItems`
(
    scheduleId        TINYTEXT PRIMARY KEY,
    userId            VARCHAR NOT NULL,
    trashType         VARCHAR NOT NULL,
    frequency         VARCHAR NOT NULL,
    scheduleDateId    VARCHAR NOT NULL,
    lastScheduledDate DATE,
    FOREIGN KEY (userId) REFERENCES `Users` (userId)
);