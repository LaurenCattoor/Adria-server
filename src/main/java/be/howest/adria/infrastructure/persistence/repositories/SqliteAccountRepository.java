package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.Drone;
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
    private final ResultSetMapper<Account> accountMapper;

    private static final String QRY_INSERT_ACCOUNT = """ 
            INSERT INTO accounts (adria_id, account_name) VALUES (?, ?);
            """;

    private static final String QRY_SELECT_ACCOUNT_BY_ID = """
            SELECT adria_id, account_name
            FROM accounts
            WHERE adria_id = ?;
            """;

    private static final String QRY_DELETE_ACCOUNT_BY_ID = """
            DELETE FROM accounts WHERE adria_id = ?;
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
                    Account account = accountMapper.map(resultSet);
                    return Optional.ofNullable(account);
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to retrieve account by ID: %s", accountId);
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }


    @Override
    public void save(Account account) {
        try (Connection connection = jdbcConnection.getConnection()) {
            // Begin transaction
            connection.setAutoCommit(false);

            // First delete the user
            removeAccountCascade(connection, account);

            // Then insert the user
            try (PreparedStatement insertStatement = connection.prepareStatement(QRY_INSERT_ACCOUNT)) {
                insertStatement.setString(1, account.getAccountId().toString());
                insertStatement.setString(2, account.getName());
                insertStatement.executeUpdate();
            }

            // Commit transaction
            connection.commit();
        } catch (SQLException e) {
            String errorMessage = String.format("Failed to save account with ID: %s", account.getAccountId());
            LOGGER.log(Level.SEVERE, errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    private void removeAccountCascade(Connection connection, Account account) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_DELETE_ACCOUNT_BY_ID)) {
            statement.setString(1, account.getAccountId().toString());
            statement.executeUpdate();
        }
    }
}
