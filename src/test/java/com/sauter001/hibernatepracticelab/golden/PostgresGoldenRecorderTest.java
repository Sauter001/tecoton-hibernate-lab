package com.sauter001.hibernatepracticelab.golden;

import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

@SpringBootTest(properties = GoldenRecorderTestBase.INSPECTOR_PROPERTY)
@Testcontainers
@Transactional
@EnabledIfSystemProperty(named = "golden.record", matches = "true")
class PostgresGoldenRecorderTest extends GoldenRecorderTestBase {

    @Container
    @ServiceConnection
    static PostgreSQLContainer db = new PostgreSQLContainer("postgres:16");

    @Override
    String dbDir() {
        return "postgresql";
    }
}
