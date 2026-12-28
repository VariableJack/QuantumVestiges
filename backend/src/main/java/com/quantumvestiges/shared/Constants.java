package com.quantumvestiges.shared;

import java.time.Duration;
import java.util.List;

public class Constants {
    // Time constants
    public final static long SECONDS_IN_MINUTE = 60;
    public final static long MINUTES_IN_HOUR = 60;
    public final static long HOURS_IN_DAY = 24;
    public final static long DAYS_IN_WEEK = 7;

    public final static long SECONDS_IN_HOUR = SECONDS_IN_MINUTE * MINUTES_IN_HOUR;
    public final static long SECONDS_IN_DAY = SECONDS_IN_MINUTE * MINUTES_IN_HOUR * HOURS_IN_DAY;
    public final static long SECONDS_IN_WEEK = SECONDS_IN_MINUTE * MINUTES_IN_HOUR * HOURS_IN_DAY * DAYS_IN_WEEK;
    public final static long MINUTES_IN_DAY = MINUTES_IN_HOUR * HOURS_IN_DAY;
    public final static long MINUTES_IN_WEEK = MINUTES_IN_HOUR * HOURS_IN_DAY * DAYS_IN_WEEK;
    // S3 constants
    public final static int S3_MAX_KEYS = 1000;
    public final static Duration PRESIGNED_URL_DURATION = Duration.ofHours(1);
    public final static String INSTALLER_FILE_NAME = "GamerParadise-Installer.exe";
    // Discussion status constants
    public final static String CLOSED_STATUS = "CLOSED";
    public final static String OPEN_STATUS = "OPEN";
    // Product status constants
    public final static String DEVELOPMENT = "DEVELOPMENT";
    public final static String RELEASE = "RELEASE";
    // UAC constants
    public final static String USER = "User";
    public final static String CONTENT_CREATOR = "Content Creator";
    public final static String MODERATOR = "Moderator";
    public final static String VIDEO_GAME_DEVELOPER = "Video Game Developer";
    public final static String ADMINISTRATOR = "Administrator";

    public final static List<String> MODERATION_TEAM = List.of(ADMINISTRATOR, MODERATOR);
    public final static List<String> DEVELOPMENT_TEAM = List.of(ADMINISTRATOR, VIDEO_GAME_DEVELOPER);
}