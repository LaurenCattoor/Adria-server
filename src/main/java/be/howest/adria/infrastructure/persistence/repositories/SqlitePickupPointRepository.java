package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.PickupPointRepository;
import be.howest.adria.domain.PickupPoint;
import be.howest.adria.infrastructure.persistence.repositories.mappers.LocationMapper;
import be.howest.adria.infrastructure.persistence.repositories.mappers.PickupPointMapper;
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

public class SqlitePickupPointRepository implements PickupPointRepository {
    private static final Logger LOGGER = Logger.getLogger(SqlitePickupPointRepository.class.getName());
    private static SqlitePickupPointRepository instance;
    private final ResultSetMapper<PickupPoint> pickupPointMapper;

    private static final String QRY_BY_ID = """
            SELECT `pickup_point_id`, `adria_id`, `pickup_point_name`, `location`
            FROM `pickup_points`
            WHERE `pickup_point_id` = ?;
            """;

    private static final String QRY_BY_ACCOUNT_ID = """
            SELECT `pickup_point_id`, `adria_id`, `pickup_point_name`, `location`
            FROM `pickup_points`
            WHERE `adria_id` = ?;
            """;

    private static final String QRY_INSERT_PICKUP_POINT = """
            INSERT INTO `pickup_points` (`pickup_point_id`, `adria_id`, `pickup_point_name`, `location`)
            VALUES (?, ?, ?, ?);
            """;

    private static final String QRY_DELETE_PICKUP_POINT_BY_ID = """
            DELETE FROM `pickup_points`
            WHERE `pickup_point_id` = ?;
            """;

    private final JdbcConnection jdbcConnection;

    public static SqlitePickupPointRepository initialize(JdbcConnection jdbcConnection, PickupPointMapper pickupPointMapper) {
        if (instance != null)
            return instance;

        instance = new SqlitePickupPointRepository(jdbcConnection, pickupPointMapper);
        return instance();
    }

    public static SqlitePickupPointRepository instance() {
        if (instance == null)
            throw new IllegalStateException("SqlitePickupPointRepository has not been initialized");

        return instance;
    }

    private SqlitePickupPointRepository(JdbcConnection jdbcConnection, PickupPointMapper pickupPointMapper) {
        this.jdbcConnection = jdbcConnection;
        this.pickupPointMapper = pickupPointMapper;
    }

    @Override
    public Optional<PickupPoint> byId(UUID id) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_ID)) {
            statement.setString(1, id.toString());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    PickupPoint pickupPoint = pickupPointMapper.map(resultSet);
                    return Optional.ofNullable(pickupPoint);
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve pickup point by id: %s", id);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public List<PickupPoint> byAccountId(UUID accountId) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_ACCOUNT_ID)) {
            statement.setString(1, accountId.toString());

            List<PickupPoint> pickupPoints = new ArrayList<>();
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    PickupPoint pickupPoint = pickupPointMapper.map(resultSet);
                    if (pickupPoint != null)
                        pickupPoints.add(pickupPoint);
                }
            }

            return pickupPoints;
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve pickup points by account id: %s", accountId);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public void save(PickupPoint pickupPoint) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_INSERT_PICKUP_POINT)) {

            statement.setString(1, pickupPoint.pickupPointId().toString());
            statement.setString(2, pickupPoint.accountId().toString());
            statement.setString(3, pickupPoint.name());
            statement.setString(4, LocationMapper.toJson(pickupPoint.location()));
            statement.executeUpdate();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to save pickup point: %s", pickupPoint);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public void remove(PickupPoint pickupPoint) {
        try (Connection connection = jdbcConnection.getConnection()) {
            connection.setAutoCommit(false);

            removePickupPointCascade(connection, pickupPoint);

            connection.commit();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to remove pickup point: %s", pickupPoint);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    private void removePickupPointCascade(Connection connection, PickupPoint pickupPoint) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_DELETE_PICKUP_POINT_BY_ID)) {
            statement.setString(1, pickupPoint.pickupPointId().toString());
            statement.executeUpdate();
        }
    }
}
