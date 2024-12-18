package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.Drone;
import be.howest.adria.domain.enums.DroneStatus;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class DroneMapper implements ResultSetMapper<Drone> {
    private static final String DRONE_ID = "drone_id";
    private static final String AMOUNT_OF_FLIGHTS = "amount_of_flights";
    private static final String MAX_CAPACITY = "max_capacity";
    private static final String CONDITION = "condition";
    private static final String STATUS = "status";

    @Override
    public Drone map(ResultSet resultSet) throws SQLException {
        if (resultSet.getString(DRONE_ID) == null)
            return null;

        UUID droneId = UUID.fromString(resultSet.getString(DRONE_ID));
        int amountOfFlights = resultSet.getInt(AMOUNT_OF_FLIGHTS);
        float maxCapacity = resultSet.getFloat(MAX_CAPACITY);
        float condition = resultSet.getFloat(CONDITION);
        DroneStatus status = DroneStatus.fromString(resultSet.getString(STATUS));

        return Drone.create(
                droneId,
                amountOfFlights,
                maxCapacity,
                condition,
                status,
                0
        );
    }
}
