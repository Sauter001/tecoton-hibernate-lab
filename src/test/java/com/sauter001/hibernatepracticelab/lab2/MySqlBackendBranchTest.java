package com.sauter001.hibernatepracticelab.lab2;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mysql.MySQLContainer;

@SpringBootTest
@Testcontainers
@Transactional
class MySqlBackendBranchTest extends BackendBranchTestBase {

    @Container
    @ServiceConnection
    static MySQLContainer db = new MySQLContainer("mysql:8.4");

    @Override
    String dbDir() {
        return "mysql";
    }
}
