package com.scd.courtly;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.TimeZone;

@SpringBootApplication
@EnableScheduling
@EnableAsync
public class CourtlyApplication {

    /** Courts, slots and the frontend all use Pakistan time, but cloud servers usually run on UTC. */
    public static final String TIME_ZONE = "Asia/Karachi";

    static {
        TimeZone.setDefault(TimeZone.getTimeZone(TIME_ZONE));
    }

    public static void main(String[] args) {
        SpringApplication.run(CourtlyApplication.class, args);
    }

}
