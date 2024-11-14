package be.howest.adria.infrastructure.persistence;

import be.howest.adria.infrastructure.persistence.migrations.Migration;
import be.howest.adria.infrastructure.persistence.migrations.Seeder;
import be.howest.adria.infrastructure.persistence.repositories.SqliteAccountRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteDroneRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqlitePickupRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteScheduleItemRepository;
import be.howest.adria.infrastructure.persistence.repositories.mappers.DroneMapper;
import be.howest.adria.infrastructure.persistence.repositories.mappers.PickupMapper;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ScheduleItemMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import be.howest.adria.infrastructure.shared.utils.Config;

import java.util.logging.Level;
import java.util.logging.Logger;

public class PersistenceModule {
    private static final Logger LOGGER = Logger.getLogger(PersistenceModule.class.getName());
    private static Config config;

    public static void init(Config cfg) {
        config = cfg;
        JdbcConnection.initialize(config.readSetting("sqlite.connectionString"));
        buildRepositories();
        migrateDatabase();
        seedDatabase();
    }

    private static void buildRepositories() {
        SqliteDroneRepository.initialize(JdbcConnection.instance(), new DroneMapper());
        SqlitePickupRepository.initialize(JdbcConnection.instance(), new PickupMapper());
        SqliteScheduleItemRepository.initialize(JdbcConnection.instance(), new ScheduleItemMapper());
        SqliteAccountRepository.initialize(JdbcConnection.instance(), null);
    }

    private static void migrateDatabase() {
        migrateReadDatabase();
    }

    private static void migrateReadDatabase() {
        String migrationFilePath = config.readSetting("sqlite.migration.file");
        LOGGER.log(Level.INFO, "Migrating database with file {0}", migrationFilePath);
        Migration.migrate(migrationFilePath, JdbcConnection.instance());
    }

    private static void seedDatabase() {
        Seeder seeder = new Seeder(
                SqliteAccountRepository.instance(),
                SqliteDroneRepository.instance(),
                SqlitePickupRepository.instance(),
                SqliteScheduleItemRepository.instance()
        );

        seeder.seed();
    }

    private PersistenceModule() {
        throw new IllegalStateException("Utility class");
    }
}