package pl.unityt.recruitment.simon;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Verifies the starter infrastructure, not the assignment's business rules. */
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class DatabaseConnectionIT {

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void connectsToPostgres() {
        assertEquals(Integer.valueOf(1), jdbc.queryForObject("select 1", Integer.class));
    }
}