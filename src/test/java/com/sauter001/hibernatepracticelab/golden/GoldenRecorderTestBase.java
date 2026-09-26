package com.sauter001.hibernatepracticelab.golden;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * hibernate-build-v1 5.1: 지원 쿼리 열 개를 하이버네이트로 실행하고 SQL을 골든 파일로 저장한다.
 * ./gradlew recordGolden 으로만 돈다 (조건 애노테이션은 상속되지 않아서 자식 클래스에 붙인다). 상속 전략을 바꿀 때마다 다시 돌리면 08, 09번이 전략별로 쌓인다.
 */
abstract class GoldenRecorderTestBase {

    static final String INSPECTOR_PROPERTY =
            "spring.jpa.properties.hibernate.session_factory.statement_inspector="
                    + "com.sauter001.hibernatepracticelab.golden.SqlCapture";

    @PersistenceContext
    EntityManager em;

    abstract String dbDir();

    @ParameterizedTest
    @EnumSource(GoldenQuery.class)
    void 하이버네이트_SQL을_녹화한다(GoldenQuery query) throws IOException {
        em.clear();
        SqlCapture.clear();

        query.run(em);

        List<String> sqls = SqlCapture.drain();
        if (sqls.isEmpty()) {
            throw new IllegalStateException("캡처된 SQL이 없다: " + query.jpql());
        }

        Path file = Path.of(System.getProperty("golden.dir"), dbDir(), query.fileName());
        Files.createDirectories(file.getParent());
        String body = "-- " + query.jpql() + "\n" + String.join(";\n", sqls) + "\n";
        Files.writeString(file, body, StandardCharsets.UTF_8);
        System.out.println("[golden] " + file);
    }
}
