package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.enums.DroneStatus;
import be.howest.adria.infrastructure.persistence.repositories.mappers.DroneMapper;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ResultSetMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteDroneRepository implements DroneRepository {
    private static final Logger LOGGER = Logger.getLogger(SqliteDroneRepository.class.getName());
    private static SqliteDroneRepository instance;
    private final ResultSetMapper<Drone> droneMapper;

    private static final String QRY_BY_ID = """
            SELECT `drone_id`, `amount_of_flights`, `max_capacity`, `condition`, `status`
            FROM `drones`
            WHERE `drone_id` = ?;
            """;

    private static final String QRY_DELETE_BY_ID = """
            DELETE FROM `drones`
            WHERE `drone_id` = ?;
            """;

    private static final String QRY_INSERT_DRONE = """
            INSERT INTO `drones` (`drone_id`, `amount_of_flights`, `max_capacity`, `condition`, `status`)
            VALUES (?, ?, ?, ?, ?);
            """;

    private static final String QRY_BY_STATUS = """
            SELECT `drone_id`, `amount_of_flights`, `max_capacity`, `condition`, `status`
            FROM `drones`
            WHERE `status` = ?;
            """;

    private final JdbcConnection jdbcConnection;

    public static SqliteDroneRepository initialize(JdbcConnection jdbcConnection, DroneMapper droneMapper) {
        if (instance != null)
            return instance;

        instance = new SqliteDroneRepository(jdbcConnection, droneMapper);
        return instance();
    }

    public static SqliteDroneRepository instance() {
        if (instance == null)
            throw new IllegalStateException("SqliteDroneRepository has not been initialized");

        return instance;
    }

    private SqliteDroneRepository(JdbcConnection jdbcConnection, DroneMapper droneMapper) {
        this.jdbcConnection = jdbcConnection;
        this.droneMapper = droneMapper;
    }

    @Override
    public Optional<Drone> byId(UUID droneId) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_ID)) {
            statement.setString(1, droneId.toString());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Drone drone = droneMapper.map(resultSet);
                    return Optional.ofNullable(drone);
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve drone by ID: %s", droneId);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public List<Drone> byStatus(DroneStatus status) {
        List<Drone> drones = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_STATUS)) {
            statement.setString(1, status.toString());

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Drone drone = droneMapper.map(resultSet);
                if (drone != null)
                    drones.add(drone);
            }

            return drones;
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve drones by status: %s", status);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public void save(Drone drone) {
        try (Connection connection = jdbcConnection.getConnection()) {
            // Begin transaction
            connection.setAutoCommit(false);

            // First delete the drone
            removeDroneCascade(connection, drone);

            // Then insert the drone
            try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_DRONE)) {
                statement.setString(1, drone.getDroneId().toString());
                statement.setInt(2, drone.getAmountOfFlights());
                statement.setFloat(3, drone.getMaxCapacity());
                statement.setFloat(4, drone.getCondition());
                statement.setString(5, drone.getDroneStatus().toString());
                statement.executeUpdate();
            }

            // Commit transaction
            connection.commit();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to save drone: %s", e);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public void remove(Drone drone) {
        try (Connection connection = jdbcConnection.getConnection()) {
            connection.setAutoCommit(false);

            removeDroneCascade(connection, drone);

            connection.commit();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to remove drone: %s", drone);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override public Optional<Drone> findAvailableDrone() {
        List<Drone> availableDrones = byStatus(DroneStatus.AVAILABLE);
        return availableDrones.isEmpty() ? Optional.empty() : Optional.of(availableDrones.get(0));
    }

    private void removeDroneCascade(Connection connection, Drone drone) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_DELETE_BY_ID)) {
            statement.setString(1, drone.getDroneId().toString());
            statement.executeUpdate();
        }
    }
}
