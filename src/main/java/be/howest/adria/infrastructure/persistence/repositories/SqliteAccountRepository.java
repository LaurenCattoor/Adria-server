package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.domain.Account;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ResultSetMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;


public class SqliteAccountRepository implements AccountRepository {
    private static final Logger LOGGER = Logger.getLogger(SqliteAccountRepository.class.getName());
    private static AccountRepository instance;
    private final JdbcConnection jdbcConnection;
    private final ResultSetMapper<Account> accountMapper; // TODO: Implement this.

    private static final String QRY_INSERT_ACCOUNT = """ 
            INSERT INTO accounts (adria_id, account_name) VALUES (?, ?);
            """;
    private static final String QRY_SELECT_ACCOUNT_BY_ID = """
            SELECT adria_id, account_name
            FROM accounts
            WHERE adria_id = ?;
            """;
    private static final String QRY_UPDATE_ACCOUNT = """
            UPDATE accounts SET account_name = ? WHERE adria_id = ?;
            """;
    private static final String QRY_DELETE_ACCOUNT_BY_ID = """
            DELETE FROM accounts WHERE adria_id = ?;
            """;
    private static final String QRY_SELECT_ALL_ACCOUNTS = """
            SELECT adria_id, account_name FROM accounts; 
            """;

    private SqliteAccountRepository(JdbcConnection jdbcConnection, ResultSetMapper<Account> accountMapper) {
        this.jdbcConnection = jdbcConnection;
        this.accountMapper = accountMapper;
    }

    public static AccountRepository initialize(JdbcConnection jdbcConnection, ResultSetMapper<Account> accountMapper) {
        if (instance != null)
            return instance;

        instance = new SqliteAccountRepository(jdbcConnection, accountMapper);
        return instance();
    }

    public static AccountRepository instance() {
        if (instance == null)
            throw new IllegalStateException("Repository is not initialized");

        return instance;
    }

    @Override
    public Optional<Account> byId(UUID accountId) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ACCOUNT_BY_ID)) {

            statement.setString(1, accountId.toString());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(
                            Account.create(
                                    UUID.fromString(resultSet.getString("adria_id")),
                                    resultSet.getString("account_name")
                            )
                    );
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve account by id", e);
            throw new IllegalStateException("Failed to retrieve account by id", e);
        }
    }


    @Override
    public void save(Account account) {
        try (Connection connection = jdbcConnection.getConnection()) {
            // Begin transaction
            connection.setAutoCommit(false);

            // First delete the user
            try (PreparedStatement deleteStatement = connection.prepareStatement(QRY_DELETE_ACCOUNT_BY_ID)) {
                deleteStatement.setString(1, account.getAccountId().toString());
                deleteStatement.executeUpdate();
            }

            // Then insert the user
            try (PreparedStatement insertStatement = connection.prepareStatement(QRY_INSERT_ACCOUNT)) {
                insertStatement.setString(1, account.getAccountId().toString());
                insertStatement.setString(2, account.getName());
                insertStatement.executeUpdate();
            }

            // Commit transaction
            connection.commit();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to save account", e);
            throw new IllegalStateException("Failed to save account", e);
        }
    }
}
