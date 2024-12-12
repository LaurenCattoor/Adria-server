package be.howest.adria.infrastructure.shared.utils;

import be.howest.adria.infrastructure.webapi.shared.LocalDateAdapter;
import be.howest.adria.infrastructure.webapi.shared.LocalDateTimeAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GsonConverter {
    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate .class, new LocalDateAdapter())
            .registerTypeAdapter(LocalDateTime .class, new LocalDateTimeAdapter())
            .create();

    private GsonConverter() {
    }

    public static String toJson(Object object) {
        return gson.toJson(object);
    }
}
