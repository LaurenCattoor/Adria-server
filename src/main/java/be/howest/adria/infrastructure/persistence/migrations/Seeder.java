package be.howest.adria.infrastructure.persistence.migrations;

import be.howest.adria.application.contracts.repositories.*;
import be.howest.adria.domain.*;
import be.howest.adria.domain.enums.*;

import java.security.SecureRandom;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

public class Seeder {
    private static final Random random = new SecureRandom();

    private final Calendar pastCalendar = Calendar.getInstance();
    private final Calendar futureCalendar = Calendar.getInstance();

    private final AccountRepository accountRepository;
    private final DroneRepository droneRepository;
    private final PickupRepository pickupRepository;
    private final ScheduleItemRepository scheduleItemRepository;
    private final PickupPointRepository pickupPointRepository;

    private final UUID accountId = UUID.fromString("f94c7857-8935-45d0-b94a-ecbd3763709a");
    private final UUID acdcId = UUID.fromString("e4130081-3082-41ed-af43-0ef2091d2b8e");

    public Seeder(
            AccountRepository accountRepository,
            DroneRepository droneRepository,
            PickupRepository pickupRepository,
            ScheduleItemRepository scheduleItemRepository,
            PickupPointRepository pickupPointRepository
    ) {
        this.accountRepository = accountRepository;
        this.droneRepository = droneRepository;
        this.pickupRepository = pickupRepository;
        this.scheduleItemRepository = scheduleItemRepository;
        this.pickupPointRepository = pickupPointRepository;

        pastCalendar.add(Calendar.YEAR, 60);
        futureCalendar.add(Calendar.YEAR, 60);
    }

    public void seed() {
        UUID stubAccountIdString = UUID.randomUUID();
        seedAccounts(stubAccountIdString);
        seedDrones();
        seedPickups();
        seedScheduleItems();
        seedPickupPoints(stubAccountIdString);
    }

    private void seedAccounts(UUID stubAccountId) {
        Account johnDoe = Account.create(UUID.randomUUID(), "John Doe");
        Account janeWoke = Account.create("Jane Woke");
        Account jinnySirry = Account.create(stubAccountId, "Jinny Sirry");
        Account jackBlack = Account.create("Jack Black");
        Account jillWhite = Account.create(accountId, "Jill White");
        Account acdc = Account.create(acdcId, "ACDC");

        accountRepository.save(johnDoe);
        accountRepository.save(janeWoke);
        accountRepository.save(jinnySirry);
        accountRepository.save(jackBlack);
        accountRepository.save(jillWhite);
        accountRepository.save(acdc);
    }

    private void seedDrones() {
        Drone drone1 = Drone.create(100, DroneStatus.AVAILABLE);
        Drone drone2 = Drone.create(200, DroneStatus.AVAILABLE);
        Drone drone3 = Drone.create(UUID.randomUUID(), 1, 25, 100f, DroneStatus.AVAILABLE, 29.1f);
        Drone drone4 = Drone.create(UUID.randomUUID(), 2, 50, 98.31f, DroneStatus.AVAILABLE, 0f);
        Drone drone5 = Drone.create(200, DroneStatus.BUSY);
        Drone drone6 = Drone.create(100, DroneStatus.DISABLED);
        Drone drone7 = Drone.create(75, DroneStatus.MAINTENANCE);
        Drone drone8 = Drone.create(200, DroneStatus.BUSY);
        Drone drone9 = Drone.create(UUID.fromString("2b1e0c4c-9877-481b-83e2-3d2860b6c141"), 30, 100, 52.14f, DroneStatus.AVAILABLE, 41.34f);

        droneRepository.save(drone1);
        droneRepository.save(drone2);
        droneRepository.save(drone3);
        droneRepository.save(drone4);
        droneRepository.save(drone5);
        droneRepository.save(drone6);
        droneRepository.save(drone7);
        droneRepository.save(drone8);
        droneRepository.save(drone9);
    }

    private void seedPickups() {
        Pickup pickup1 = Pickup.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                new Date(),
                new Location(34.0522, -118.2437, 50.0),
                PickupStatus.COMPLETED,
                TrashType.RECYCLABLE
        );

        Pickup pickup2 = Pickup.create(
                UUID.fromString("e290f1ee-6c54-4b01-90e6-d701748f0853"),
                UUID.fromString("f290f1ee-6c54-4b01-90e6-d701748f0854"),
                UUID.fromString("c290f1ee-6c54-4b01-90e6-d701748f0855"),
                generateRandomPastDate(),
                new Location(40.7128, -74.0060, 20.0),
                PickupStatus.BUSY,
                TrashType.BULK
        );

        Pickup pickup3 = Pickup.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                generateRandomFutureDate(),
                new Location(51.5074, -0.1278, 30.0),
                PickupStatus.SCHEDULED,
                TrashType.HAZARDOUS
        );

        Pickup pickup4 = Pickup.create(
                UUID.fromString("a290f1ee-6c54-4b01-90e6-d701748f0857"),
                UUID.fromString("b290f1ee-6c54-4b01-90e6-d701748f0858"),
                generateRandomPastDate(),
                new Location(48.8566, 2.3522, 40.0),
                PickupStatus.BUSY,
                TrashType.BULK
        );

        Pickup pickup5 = Pickup.create(
                UUID.fromString("2b1e0c4c-9877-481b-83e2-3d2860b6c141"),
                accountId,
                UUID.fromString("340b4c9f-9cdb-435b-affb-93fb2bd4ca0f"),
                generateRandomFutureDate(),
                new Location(35.6895, 139.6917, 60.0),
                PickupStatus.CANCELED,
                TrashType.HOUSEHOLD
        );

        pickupRepository.save(pickup1);
        pickupRepository.save(pickup2);
        pickupRepository.save(pickup3);
        pickupRepository.save(pickup4);
        pickupRepository.save(pickup5);
    }

    private void seedScheduleItems() {
        ScheduleItem scheduleItem1 = ScheduleItem.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                TrashType.BULK,
                ScheduleFrequency.WEEKLY,
                new ScheduleDate(DayOfTheWeek.FRIDAY, 3624528455000L),
                generateRandomPastDate(),
                false
        );

        ScheduleItem scheduleItem2 = ScheduleItem.create(
                TrashType.HOUSEHOLD,
                ScheduleFrequency.MONTHLY,
                new ScheduleDate(DayOfTheWeek.MONDAY, 3624442055000L),
                generateRandomPastDate(),
                true
        );

        ScheduleItem scheduleItem3 = ScheduleItem.create(
                UUID.randomUUID(),
                UUID.fromString("54d0e01d-58cd-4d6e-b11b-8d9a0a28dc5c"),
                TrashType.RECYCLABLE,
                ScheduleFrequency.BI_WEEKLY,
                new ScheduleDate(DayOfTheWeek.WEDNESDAY, 3624614855000L),
                generateRandomPastDate(),
                false
        );

        ScheduleItem scheduleItem4 = ScheduleItem.create(
                TrashType.HAZARDOUS,
                ScheduleFrequency.MONTHLY,
                new ScheduleDate(DayOfTheWeek.SUNDAY, 3624701255000L),
                generateRandomPastDate(),
                true
        );

        ScheduleItem scheduleItem5 = ScheduleItem.create(
                UUID.fromString("e62166cf-3d7e-4eea-a717-331fdcac66f2"),
                accountId,
                TrashType.BULK,
                ScheduleFrequency.WEEKLY,
                new ScheduleDate(DayOfTheWeek.TUESDAY, 3624553655000L),
                generateRandomPastDate(),
                false
        );

        scheduleItemRepository.save(scheduleItem1);
        scheduleItemRepository.save(scheduleItem2);
        scheduleItemRepository.save(scheduleItem3);
        scheduleItemRepository.save(scheduleItem4);
        scheduleItemRepository.save(scheduleItem5);
    }

    private void seedPickupPoints(UUID stubAccountId) {
        PickupPoint pickupPoint1 = PickupPoint.create(
                stubAccountId,
                "Home",
                new Location(35.6895, 139.6917, 60.0)
        );

        PickupPoint pickupPoint2 = PickupPoint.create(
                stubAccountId,
                "Restaurant",
                new Location(40.7128, -74.0060, 20.0)
        );

        PickupPoint pickupPoint3 = PickupPoint.create(
                stubAccountId,
                "Work",
                new Location(51.5074, -0.1278, 30.0)
        );

        PickupPoint pickupPoint4 = PickupPoint.create(
                accountId,
                "Work",
                new Location(48.8566, 2.3522, 40.0)
        );

        PickupPoint pickupPoint5 = PickupPoint.create(
                accountId,
                "Home",
                new Location(35.6895, 139.6917, 60.0)
        );

        pickupPointRepository.save(pickupPoint1);
        pickupPointRepository.save(pickupPoint2);
        pickupPointRepository.save(pickupPoint3);
        pickupPointRepository.save(pickupPoint4);
        pickupPointRepository.save(pickupPoint5);
    }

    /**
     * Generate a random past date between 1 and 7 days ago from now.
     *
     * @return Date
     */
    private Date generateRandomPastDate() {
        pastCalendar.add(Calendar.DAY_OF_YEAR, -random.nextInt(1, 8));
        return pastCalendar.getTime();
    }

    /**
     * Generate a random future date between 1 and 7 days from now.
     *
     * @return Date
     */
    private Date generateRandomFutureDate() {
        futureCalendar.add(Calendar.DAY_OF_YEAR, random.nextInt(1, 8));
        return futureCalendar.getTime();
    }
}
