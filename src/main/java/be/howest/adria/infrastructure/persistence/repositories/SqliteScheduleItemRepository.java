package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.domain.ScheduleItem;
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

public class SqliteScheduleItemRepository implements ScheduleItemRepository {
    private static final Logger LOGGER = Logger.getLogger(SqliteScheduleItemRepository.class.getName());
    private static ScheduleItemRepository instance;
    private final JdbcConnection jdbcConnection;
    private final ResultSetMapper<ScheduleItem> scheduleItemMapper;

    private static final String QRY_BY_SCHEDULE_ITEM_ID = """
            SELECT psi.`adria_id`, si.`schedule_item_id`, si.`trash_type`, si.`frequency`, si.`day`, si.`time`,
                   si.`last_scheduled_date`, si.`disabled`
            FROM schedule_items si
            LEFT JOIN profile_schedule_items psi
                ON psi.schedule_item_id = si.schedule_item_id
            WHERE si.schedule_item_id = ?;
            """;

    private static final String QRY_BY_ACCOUNT_ID = """
            SELECT psi.`adria_id`, si.`schedule_item_id`, si.`trash_type`, si.`frequency`, si.`day`, si.`time`, si.`last_scheduled_date`, si.`disabled`
            FROM schedule_items si
            LEFT JOIN profile_schedule_items psi ON psi.schedule_item_id = si.schedule_item_id
            WHERE psi.adria_id = ?;
            """;

    private static final String QRY_INSERT_SCHEDULE_ITEM_INTO_SCHEDULE_ITEMS = """
            INSERT INTO schedule_items (`schedule_item_id`, `trash_type`, `frequency`, `day`, `time`, `last_scheduled_date`, `disabled`)
            VALUES (?, ?, ?, ?, ?, ?, ?);
            """;

    private static final String QRY_INSERT_SCHEDULE_ITEM_INTO_PROFILE_SCHEDULE_ITEMS = """
            INSERT INTO profile_schedule_items (`adria_id`, `schedule_item_id`)
            VALUES (?, ?);
            """;

    private static final String QRY_DELETE_SCHEDULE_ITEM = """
            UPDATE schedule_items SET disabled = 1 WHERE schedule_item_id = ?;
            """;

    private static final String QRY_UPDATE_SCHEDULE_ITEM = """
            UPDATE schedule_items SET last_scheduled_date = ?, disabled = ?
            WHERE schedule_item_id = ?;
            """;

    public static ScheduleItemRepository initialize(
            JdbcConnection jdbcConnection,
            ResultSetMapper<ScheduleItem> scheduleItemMapper) {
        if (instance != null)
            return instance;

        instance = new SqliteScheduleItemRepository(jdbcConnection, scheduleItemMapper);
        return instance();
    }

    public static ScheduleItemRepository instance() {
        if (instance == null)
            throw new IllegalStateException("Repository is not initialized");

        return instance;
    }

    private SqliteScheduleItemRepository(
            JdbcConnection jdbcConnection,
            ResultSetMapper<ScheduleItem> scheduleItemMapper) {
        this.jdbcConnection = jdbcConnection;
        this.scheduleItemMapper = scheduleItemMapper;
    }


    @Override
    public void save(ScheduleItem scheduleItem) {
        try (Connection connection = jdbcConnection.getConnection()) {
            boolean exists = byId(scheduleItem.getScheduleId()).isPresent();
            if (exists) {
                updateScheduleItem(connection, scheduleItem);
            } else {
                // Begin transaction
                connection.setAutoCommit(false);

                addScheduleItemToScheduleItems(connection, scheduleItem);
                addScheduleItemToProfile(connection, scheduleItem.getAccountId(), scheduleItem.getScheduleId());
            }
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to save schedule item: %s", scheduleItem);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    private void updateScheduleItem(Connection connection, ScheduleItem scheduleItem) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_UPDATE_SCHEDULE_ITEM)) {
            statement.setDate(1, new java.sql.Date(scheduleItem.getLastScheduleDate().getTime()));
            statement.setBoolean(2, scheduleItem.isDisabled());
            statement.setString(3, scheduleItem.getScheduleId().toString());
            statement.executeUpdate();
        }
    }

    private void addScheduleItemToProfile(Connection connection, UUID adriaId, UUID scheduleItemId) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_SCHEDULE_ITEM_INTO_PROFILE_SCHEDULE_ITEMS)) {
            statement.setString(1, adriaId.toString());
            statement.setString(2, scheduleItemId.toString());
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to add schedule item: %s to profile: %s", scheduleItemId, adriaId);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    private void addScheduleItemToScheduleItems(Connection connection, ScheduleItem scheduleItem) throws SQLException {
        // First delete the schedule item
        removeScheduleItemCascade(connection, scheduleItem);

        // Then insert the schedule item
        try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_SCHEDULE_ITEM_INTO_SCHEDULE_ITEMS)) {
            statement.setString(1, scheduleItem.getScheduleId().toString());
            statement.setString(2, scheduleItem.getTrashType().toString());
            statement.setString(3, scheduleItem.getFrequency().toString());
            statement.setString(4, scheduleItem.getScheduleDate().scheduleDay().toString());
            statement.setLong(5, scheduleItem.getScheduleDate().scheduleTime());
            statement.setDate(6, new java.sql.Date(scheduleItem.getLastScheduleDate().getTime()));
            statement.setBoolean(7, scheduleItem.isDisabled());
            statement.executeUpdate();
        }

        // Commit transaction
        connection.commit();
    }

    @Override
    public void remove(ScheduleItem scheduleItem) {
        try (Connection connection = jdbcConnection.getConnection()) {
            connection.setAutoCommit(false);

            removeScheduleItemCascade(connection, scheduleItem);

            connection.commit();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to remove schedule item: %s", scheduleItem);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public Optional<ScheduleItem> byId(UUID id) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_SCHEDULE_ITEM_ID)) {
            statement.setString(1, id.toString());
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    ScheduleItem scheduleItem = scheduleItemMapper.map(resultSet);
                    return Optional.of(scheduleItem);
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve schedule item by ID: %s", id);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    @Override
    public List<ScheduleItem> byAccountId(UUID accountId) {
        List<ScheduleItem> scheduleItems = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_ACCOUNT_ID)) {
            statement.setString(1, accountId.toString());
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    ScheduleItem scheduleItem = scheduleItemMapper.map(resultSet);
                    if (scheduleItem != null)
                        scheduleItems.add(scheduleItem);
                }
            }

            return scheduleItems;
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve schedule items by account id: %s", accountId);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    private void removeScheduleItemCascade(Connection connection, ScheduleItem scheduleItem) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_DELETE_SCHEDULE_ITEM)) {
            statement.setString(1, scheduleItem.getScheduleId().toString());
            statement.executeUpdate();
        }
    }
}
