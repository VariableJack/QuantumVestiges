package com.quantumvestiges.shared;

import java.time.Duration;
import java.util.List;

public class Constants {
    // Time constants
    public static final long SECONDS_IN_MINUTE = 60;
    public static final long MINUTES_IN_HOUR = 60;
    public static final long HOURS_IN_DAY = 24;
    public static final long DAYS_IN_WEEK = 7;

    public static final long SECONDS_IN_HOUR = SECONDS_IN_MINUTE * MINUTES_IN_HOUR;
    public static final long SECONDS_IN_DAY = SECONDS_IN_MINUTE * MINUTES_IN_HOUR * HOURS_IN_DAY;
    public static final long SECONDS_IN_WEEK = SECONDS_IN_MINUTE * MINUTES_IN_HOUR * HOURS_IN_DAY * DAYS_IN_WEEK;
    public static final long MINUTES_IN_DAY = MINUTES_IN_HOUR * HOURS_IN_DAY;
    public static final long MINUTES_IN_WEEK = MINUTES_IN_HOUR * HOURS_IN_DAY * DAYS_IN_WEEK;
    // S3 constants
    public static final int S3_MAX_KEYS = 1000;
    public static final Duration PRESIGNED_URL_DURATION = Duration.ofHours(1);
    public static final String INSTALLER_FILE_NAME = "GamerParadise-Installer.exe";
    // Discussion status constants
    public static final String CLOSED_STATUS = "CLOSED";
    public static final String OPEN_STATUS = "OPEN";
    // Product status constants
    public static final String DEVELOPMENT = "DEVELOPMENT";
    public static final String RELEASE = "RELEASE";
    // UAC constants
    public static final String USER = "User";
    public static final String CONTENT_CREATOR = "Content Creator";
    public static final String MODERATOR = "Moderator";
    public static final String VIDEO_GAME_DEVELOPER = "Video Game Developer";
    public static final String ADMINISTRATOR = "Administrator";

    public static final List<String> MODERATION_TEAM = List.of(ADMINISTRATOR, MODERATOR);
    public static final List<String> DEVELOPMENT_TEAM = List.of(ADMINISTRATOR, VIDEO_GAME_DEVELOPER);
}