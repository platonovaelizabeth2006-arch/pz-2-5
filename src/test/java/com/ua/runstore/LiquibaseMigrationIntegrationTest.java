package com.ua.runstore;

import com.ua.runstore.repository.GearRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class LiquibaseMigrationIntegrationTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private GearRepository repository;

    @Test
    void liquibaseAppliedAllChangesetsAndSeededData() {
        List<String> executedIds = jdbcTemplate.queryForList(
                "SELECT id FROM databasechangelog ORDER BY orderexecuted",
                String.class
        );

        assertThat(executedIds).containsExactly(
                "001-create-gear",
                "002-seed-gear",
                "003-view-and-function",
                "004-seed-more-gear"
        );
        assertThat(repository.count()).isGreaterThanOrEqualTo(16);
    }
}
