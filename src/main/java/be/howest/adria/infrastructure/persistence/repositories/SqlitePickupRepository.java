package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.enums.PickupStatus;
import be.howest.adria.infrastructure.persistence.repositories.mappers.LocationMapper;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ResultSetMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqlitePickupRepository implements PickupRepository {
    private static final Logger LOGGER = Logger.getLogger(SqlitePickupRepository.class.getName());
    private static PickupRepository instance;
    private final JdbcConnection jdbcConnection;
    private final ResultSetMapper<Pickup> pickupMapper;

    private static final String QRY_FIND_ALL = """
            SELECT `pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`
            FROM `pickups`;
            """;

    private static final String QRY_FIND_BY_ACCOUNT_ID = """
            SELECT `pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`
            FROM `pickups`
            WHERE `adria_id` = ?;
            """;

    private static final String QRY_FIND_BY_ACCOUNT_ID_AND_STATUS = """
            SELECT `pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`
            FROM `pickups`
            WHERE `adria_id` = ? AND `status` = ?;
            """;

    private static final String QRY_FIND_BY_ID = """
            SELECT `pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`
            FROM `pickups`
            WHERE `pickup_id` = ?;
            """;

    private static final String QRY_INSERT_PICKUP = """ 
            INSERT INTO `pickups` (`pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`)
            VALUES (?, ?, ?, ?, ?, ?, ?);
            """;

    private static final String QRY_DELETE_PICKUP_BY_ID = """
            DELETE FROM `pickups`
            WHERE `pickup_id` = ?;
            """;

    public static PickupRepository initialize(
            JdbcConnection jdbcConnection,
            ResultSetMapper<Pickup> pickupMapper) {
        if (instance != null)
            return instance;

        instance = new SqlitePickupRepository(jdbcConnection, pickupMapper);
        return instance();
    }

    public static PickupRepository instance() {
        if (instance == null)
            throw new IllegalStateException("Repository is not initialized");

        return instance;
    }

    private SqlitePickupRepository(
            JdbcConnection jdbcConnection,
            ResultSetMapper<Pickup> pickupMapper) {
        this.jdbcConnection = jdbcConnection;
        this.pickupMapper = pickupMapper;
    }

    @Override
    public List<Pickup> findAll() {
        List<Pickup> pickups = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Pickup pickup = pickupMapper.map(resultSet);
                if (pickup != null)
                    pickups.add(pickup);
            }

            return pickups;
        } catch (SQLException e) {
            String errorMessage = "Failed to retrieve all pickups.";
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public List<Pickup> byAccountId(UUID accountId) {
        List<Pickup> pickups = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_BY_ACCOUNT_ID)) {

            statement.setString(1, accountId.toString());
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Pickup pickup = pickupMapper.map(resultSet);
                if (pickup != null)
                    pickups.add(pickup);
            }

            pickups.sort(Comparator.comparing(Pickup::getPickupTime));
            return pickups;
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve pickups by account ID: %s", accountId);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public List<Pickup> byAccountIdAndStatus(UUID accountId, PickupStatus status) {
        List<Pickup> pickups = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_BY_ACCOUNT_ID_AND_STATUS)) {

            statement.setString(1, accountId.toString());
            statement.setString(2, status.toString());
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Pickup pickup = pickupMapper.map(resultSet);
                if (pickup != null)
                    pickups.add(pickup);
            }

            pickups.sort(Comparator.comparing(Pickup::getPickupTime));
            return pickups;
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve pickups by account ID: %s and status: %s", accountId, status);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public Optional<Pickup> byId(UUID id) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_BY_ID)) {

            statement.setString(1, id.toString());
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Pickup pickup = pickupMapper.map(resultSet);
                    return Optional.ofNullable(pickup);
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve pickup by ID: %s", id);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public void save(Pickup pickup) {
        try (Connection connection = jdbcConnection.getConnection()) {
            // Begin transaction
            connection.setAutoCommit(false);

            // First delete the drone
            removePickupCascade(connection, pickup);

            // Then insert the drone
            try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_PICKUP)) {
                statement.setString(1, pickup.getPickupId().toString());
                statement.setString(2, pickup.getAccountId().toString());
                statement.setString(3, pickup.getDroneId().toString());
                statement.setString(4, LocationMapper.toJson(pickup.getPickupLocation()));
                statement.setTimestamp(5, new java.sql.Timestamp(pickup.getPickupTime().getTime()));
                statement.setString(6, pickup.getTrashType().toString());
                statement.setString(7, pickup.getStatus().toString());
                statement.executeUpdate();
            }

            // Commit transaction
            connection.commit();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to save a pickup: %s", pickup);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    private void removePickupCascade(Connection connection, Pickup pickup) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_DELETE_PICKUP_BY_ID)) {
            statement.setString(1, pickup.getPickupId().toString());
            statement.executeUpdate();
        }
    }
}