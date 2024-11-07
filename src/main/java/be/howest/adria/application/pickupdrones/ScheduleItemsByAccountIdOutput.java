package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.ScheduleItem;

import java.util.ArrayList;
import java.util.List;

public class ScheduleItemsByAccountIdOutput {
    public final List<ScheduleItem> scheduleItems = new ArrayList<>();

    public ScheduleItemsByAccountIdOutput(List<ScheduleItem> scheduleItems) {
        this.scheduleItems.addAll(scheduleItems);
    }
}
