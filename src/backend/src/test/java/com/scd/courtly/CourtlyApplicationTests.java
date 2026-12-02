package com.scd.courtly;

import com.scd.courtly.support.IntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.TimeZone;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Application starts")
class CourtlyApplicationTests extends IntegrationTest {

    @Test
    @DisplayName("Spring context loads and seed data is present")
    void contextLoads() {
        assertThat(playerRepository.count()).isGreaterThanOrEqualTo(10);
    }

    @Test
    @DisplayName("runs on Pakistan time even when the server's clock is set to UTC")
    void usesPakistanTime() {
        assertThat(TimeZone.getDefault().getID()).isEqualTo("Asia/Karachi");
    }
}
