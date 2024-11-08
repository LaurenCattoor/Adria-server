package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.Pickup;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ResultSetMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;

public class SqlitePickupRepository implements PickupRepository {
    private static final Logger LOGGER = Logger.getLogger(SqlitePickupRepository.class.getName());
    private static PickupRepository instance;
    private final JdbcConnection jdbcConnection;
    private final ResultSetMapper<Pickup> pickupMapper;

    private static final String QRY_FIND_ALL = """
           SELECT `pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`
           FROM pickups;
            """;

    private static final String QRY_FIND_BY_ACCOUNT_ID = """
            SELECT `pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`
            FROM pickups
            WHERE adria_id = ?;
            """;

    private static final String QRY_FIND_BY_ID = """
            SELECT `pickup_id`, `adria_id`, `drone_id`, `location`, `date_time`, `trash_type`, `status`
            FROM pickups
            WHERE pickup_id = ?;
            """;

    private static final String QRY_INSERT_PICKUP = """ 
    INSERT INTO pickups (pickup_id, adria_id, drone_id, location, date_time, trash_type, status)
    VALUES (?, ?, ?, ?, ?, ?, ?);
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
                pickups.add(pickupMapper.map(resultSet));
            }
        } catch (SQLException e) {
            LOGGER.severe("Failed to retrieve all pickups: " + e.getMessage());
            throw new IllegalStateException("Failed to retrieve all pickups", e);
        }
        return pickups;
    }

    @Override
    public List<Pickup> byAccountId(UUID accountId) {
        List<Pickup> pickups = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_BY_ACCOUNT_ID)) {

            statement.setString(1, accountId.toString());
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                pickups.add(pickupMapper.map(resultSet));
            }
        } catch (SQLException e) {
            LOGGER.severe("Failed to retrieve pickups by account ID " + accountId + ": " + e.getMessage());
            throw new IllegalStateException("Failed to retrieve pickups by account ID", e);
        }
        return pickups;
    }

    @Override
    public Optional<Pickup> byId(UUID id) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_BY_ID)) {

            statement.setString(1, id.toString());
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.ofNullable(pickupMapper.map(resultSet));
                }
            }
        } catch (SQLException e) {
            LOGGER.severe("Failed to retrieve pickup by ID " + id + ": " + e.getMessage());
            throw new IllegalStateException("Failed to retrieve pickup by ID", e);
        }
        return Optional.empty();
    }

    @Override
    public void save(Pickup pickup) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_INSERT_PICKUP)) {

            statement.setString(1, pickup.getPickupId().toString());
            statement.setString(2, pickup.getAccountId().toString());
            statement.setString(3, pickup.getDroneId().toString());
            statement.setString(4, String.format("%f,%f,%f", pickup.getPickupLocation().latitude(), pickup.getPickupLocation().longitude(), pickup.getPickupLocation().height()));
            statement.setTimestamp(5, new java.sql.Timestamp(pickup.getPickupTime().getTime()));
            statement.setString(6, pickup.getTrashType().toString());
            statement.setString(7, pickup.getStatus().toString());
            System.out.println("Executing statement: " + statement);
            statement.executeUpdate();

        } catch (SQLException e) {
            LOGGER.severe("Failed to save pickup: " + e.getMessage());
            throw new IllegalStateException("Failed to save pickup", e);
        }
    }
}