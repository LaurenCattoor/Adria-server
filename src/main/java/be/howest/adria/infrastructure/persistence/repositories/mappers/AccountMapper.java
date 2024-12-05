package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.Account;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class AccountMapper implements ResultSetMapper<Account> {
    private static final String ADRIA_ID = "adria_id";
    private static final String ACCOUNT_NAME = "account_name";

    @Override
    public Account map(ResultSet resultSet) throws SQLException {
        if (
            resultSet.getString(ADRIA_ID) == null ||
            resultSet.getString(ACCOUNT_NAME) == null
        )
            return null;

        UUID accountId = UUID.fromString(resultSet.getString(ADRIA_ID));
        String name = resultSet.getString(ACCOUNT_NAME);

        return Account.create(
                accountId,
                name
        );
    }
}
