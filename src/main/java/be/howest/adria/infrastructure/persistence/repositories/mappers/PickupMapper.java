package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.Location;
import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.enums.PickupStatus;
import be.howest.adria.domain.enums.TrashType;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.UUID;

public class PickupMapper implements ResultSetMapper<Pickup> {
    private static final String PICKUP_ID = "pickup_id";
    private static final String DRONE_ID = "drone_id";
    private static final String ACCOUNT_ID = "adria_id";
    private static final String PICKUP_TIME = "date_time";
    private static final String PICKUP_LOCATION = "location";
    private static final String TRASH_TYPE = "trash_type";
    private static final String STATUS = "status";

    @Override
    public Pickup map(ResultSet resultSet) throws SQLException {
        if (resultSet.getString(PICKUP_ID) == null) {
            return null;
        }

        UUID pickupId = UUID.fromString(resultSet.getString(PICKUP_ID));
        UUID droneId = UUID.fromString(resultSet.getString(DRONE_ID));
        UUID accountId = UUID.fromString(resultSet.getString(ACCOUNT_ID));
        java.util.Date pickupTime = getPickupTime(resultSet);
        Location pickupLocation = LocationMapper.fromJsonStr(resultSet.getString(PICKUP_LOCATION));
        TrashType trashType = TrashType.fromString(resultSet.getString(TRASH_TYPE));
        PickupStatus status = PickupStatus.fromString(resultSet.getString(STATUS));

        return Pickup.create(pickupId, droneId, accountId, pickupTime, pickupLocation, status, trashType);
    }

    private Date getPickupTime(ResultSet resultSet) throws SQLException {
        Timestamp timestamp = resultSet.getTimestamp(PICKUP_TIME);
        return (timestamp != null) ? new java.util.Date(timestamp.getTime()) : null;
    }
}
