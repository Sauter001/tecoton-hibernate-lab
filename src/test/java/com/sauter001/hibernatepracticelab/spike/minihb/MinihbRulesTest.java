package com.sauter001.hibernatepracticelab.spike.minihb;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * hibernate-build-v1 2.3, 2.6, 8.1의 규칙 중 코드로 검사할 수 있는 것만 모았다.
 * 소스 파일을 직접 읽어서 본다. import 목록이 곧 증거다.
 */
class MinihbRulesTest {

    private static final Path ROOT = Path.of("src/main/java/com/sauter001/hibernatepracticelab/spike/minihb");
    private static final Pattern SQM_NAMED_TYPE =
            Pattern.compile("\\b(class|record|interface|enum)\\s+Sqm\\w*");

    @Test
    void minihb는_하이버네이트와_파서_생성기에_의존하지_않는다() {
        assertThat(sources(ROOT))
                .allSatisfy(file -> assertThat(read(file))
                        .as(file.toString())
                        .doesNotContain("org.hibernate")
                        .doesNotContain("org.antlr")
                        .doesNotContain("javacc"));
    }

    @Test
    void 이름은_Qm으로_짓고_Sqm으로_짓지_않는다() {
        assertThat(sources(ROOT))
                .allSatisfy(file -> assertThat(SQM_NAMED_TYPE.matcher(read(file)).find())
                        .as(file + " 에 Sqm으로 시작하는 타입이 있다")
                        .isFalse());
    }

    @Test
    void 빌더는_hql_패키지를_거치지_않는다() {
        assertNoReferenceToHql(ROOT.resolve("builder"));
    }

    @Test
    void MethodNameParser는_hql_패키지를_import하지_않는다() {
        assertNoReferenceToHql(ROOT.resolve("derived"));
    }

    private static void assertNoReferenceToHql(Path dir) {
        assertThat(sources(dir))
                .allSatisfy(file -> assertThat(read(file))
                        .as(file.toString())
                        .doesNotContain("minihb.hql"));
    }

    private static List<Path> sources(Path dir) {
        if (!Files.isDirectory(dir)) {
            return List.of();
        }
        try (Stream<Path> walk = Files.walk(dir)) {
            return walk.filter(p -> p.toString().endsWith(".java"))
                    .filter(p -> !p.getFileName().toString().equals("package-info.java"))
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static String read(Path file) {
        try {
            return Files.readString(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
