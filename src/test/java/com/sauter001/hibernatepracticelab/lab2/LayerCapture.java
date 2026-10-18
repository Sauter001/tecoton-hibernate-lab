package com.sauter001.hibernatepracticelab.lab2;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * hibernate-labs-v3 실습 2의 3번: SQM 덤프, SQL AST 덤프, 최종 SQL을 층별로 떼어 파일로 남긴다.
 * 두 DB의 같은 층 파일끼리 diff를 뜨면 어디서부터 갈라지는지 보인다. 같은지 다른지 판정은 여기서 하지 않는다.
 * 로거 이름은 hibernate-core 7.4.1의 SqmTreePrinter, SqlTreePrinter, SqlStatementLogger에서 확인했다.
 */
final class LayerCapture implements AutoCloseable {

    enum Layer {
        SQM("org.hibernate.orm.query.sqm.ast", "1-sqm.txt"),
        SQL_AST("org.hibernate.orm.sql.ast.tree", "2-sql-ast.txt"),
        SQL("org.hibernate.SQL", "3-sql.txt");

        final String loggerName;
        final String fileName;

        Layer(String loggerName, String fileName) {
            this.loggerName = loggerName;
            this.fileName = fileName;
        }
    }

    private final Map<Layer, ListAppender<ILoggingEvent>> appenders = new EnumMap<>(Layer.class);

    private LayerCapture() {
        for (Layer layer : Layer.values()) {
            ListAppender<ILoggingEvent> appender = new ListAppender<>();
            appender.start();
            logger(layer).addAppender(appender);
            appenders.put(layer, appender);
        }
    }

    static LayerCapture start() {
        return new LayerCapture();
    }

    /** 층마다 파일 하나씩 쓴다. 한 층이라도 비어 있으면 캡처가 실패한 것이라 아무것도 쓰지 않는다. */
    void writeTo(Path dir) {
        Map<Layer, String> bodies = new EnumMap<>(Layer.class);
        for (Layer layer : Layer.values()) {
            List<ILoggingEvent> events = appenders.get(layer).list;
            if (events.isEmpty()) {
                // 같은 컨텍스트에서 같은 쿼리를 두 번 돌리면 플랜 캐시에 걸려 덤프가 안 찍힐 수 있다 (실습 8)
                throw new IllegalStateException(layer + " 층이 하나도 안 찍혔다. 로그 레벨(2.10)이나 플랜 캐시를 확인한다: "
                        + layer.loggerName);
            }
            bodies.put(layer, events.stream()
                    .map(ILoggingEvent::getFormattedMessage)
                    .collect(Collectors.joining("\n\n")));
        }
        try {
            Files.createDirectories(dir);
            for (Map.Entry<Layer, String> entry : bodies.entrySet()) {
                Files.writeString(dir.resolve(entry.getKey().fileName), entry.getValue() + "\n", StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        System.out.println("[lab2] " + dir.toAbsolutePath());
    }

    @Override
    public void close() {
        appenders.forEach((layer, appender) -> {
            logger(layer).detachAppender(appender);
            appender.stop();
        });
    }

    private static Logger logger(Layer layer) {
        return (Logger) LoggerFactory.getLogger(layer.loggerName);
    }
}
