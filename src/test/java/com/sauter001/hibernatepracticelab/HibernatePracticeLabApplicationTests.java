package com.sauter001.hibernatepracticelab;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

@SpringBootTest
@Testcontainers
class HibernatePracticeLabApplicationTests {

    // 상속 전략을 TABLE_PER_CLASS로 바꿔도 부팅되는지 이 테스트로 확인한다 (labs-v3 2.13)
    @Container
    @ServiceConnection
    static PostgreSQLContainer db = new PostgreSQLContainer("postgres:16");

    @Test
    void contextLoads() {
    }

}
