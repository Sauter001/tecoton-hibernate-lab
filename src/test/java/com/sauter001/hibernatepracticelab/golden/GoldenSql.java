package com.sauter001.hibernatepracticelab.golden;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

/**
 * 녹화된 골든 SQL을 읽는다. minihb 출력과 비교하는 테스트에서 쓴다.
 * 무엇을 정규화할지는 여기서 정하지 않는다. 그 판단이 hibernate-build-v1 5.2의 숙제다.
 */
public final class GoldenSql {

    public enum Db {
        MYSQL("mysql"), POSTGRESQL("postgresql");

        final String dir;

        Db(String dir) {
            this.dir = dir;
        }
    }

    private GoldenSql() {
    }

    /** 첫 줄의 JPQL 주석을 뺀 SQL 본문을 돌려준다. */
    public static String load(Db db, GoldenQuery query) {
        String path = "/golden/" + db.dir + "/" + query.fileName();
        try (InputStream in = GoldenSql.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("골든 파일이 없다: " + path + " (./gradlew recordGolden 으로 녹화한다)");
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).lines()
                    .filter(line -> !line.startsWith("--"))
                    .collect(Collectors.joining("\n"))
                    .strip();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
