package dev.claudevisuals;

import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public final class Config {
    public static final String[][] ZONES = {
        {"Europe/Kaliningrad", "Калининград"}, {"Europe/Moscow", "Москва"},
        {"Europe/Samara", "Самара"}, {"Asia/Yekaterinburg", "Екатеринбург"},
        {"Asia/Omsk", "Омск"}, {"Asia/Novosibirsk", "Новосибирск"},
        {"Asia/Irkutsk", "Иркутск"}, {"Asia/Yakutsk", "Якутск"},
        {"Asia/Vladivostok", "Владивосток"}, {"Asia/Kamchatka", "Камчатка"},
        {"Europe/Minsk", "Минск"}, {"Europe/Kyiv", "Киев"},
        {"Asia/Almaty", "Алматы"}, {"Europe/London", "Лондон"},
        {"Europe/Berlin", "Берлин"}, {"America/New_York", "Нью-Йорк"}
    };
    public static int zone = 1; // МСК по умолчанию

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("claudevisuals.txt");
    }

    public static void load() {
        try {
            String id = Files.readString(file()).trim();
            for (int i = 0; i < ZONES.length; i++) if (ZONES[i][0].equals(id)) zone = i;
        } catch (Exception ignored) { } // файла ещё нет
    }

    public static void shift(int step) {
        zone = Math.floorMod(zone + step, ZONES.length);
        try {
            Files.writeString(file(), ZONES[zone][0]);
        } catch (Exception e) {
            System.err.println("ClaudeVisuals: настройки не сохранены: " + e);
        }
    }

    public static ZonedDateTime now() {
        return ZonedDateTime.now(ZoneId.of(ZONES[zone][0]));
    }
}
