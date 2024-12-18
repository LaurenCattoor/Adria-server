package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.Location;
import be.howest.adria.domain.PickupPoint;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class PickupPointMapper implements ResultSetMapper<PickupPoint> {
    private static final String PICKUP_POINT_ID = "pickup_point_id";
    private static final String ADRIA_ID = "adria_id";
    private static final String PICKUP_POINT_NAME = "pickup_point_name";
    private static final String LOCATION = "location";

    @Override
    public PickupPoint map(ResultSet resultSet) throws SQLException {
        if (resultSet.getString(PICKUP_POINT_ID) == null) {
            return null;
        }

        UUID pickupPointId = UUID.fromString(resultSet.getString(PICKUP_POINT_ID));
        UUID accountId = UUID.fromString(resultSet.getString(ADRIA_ID));
        String pickupPointName = resultSet.getString(PICKUP_POINT_NAME);
        Location location = LocationMapper.fromJsonStr(resultSet.getString(LOCATION));

        return PickupPoint.create(pickupPointId, accountId, pickupPointName, location);
    }
}
