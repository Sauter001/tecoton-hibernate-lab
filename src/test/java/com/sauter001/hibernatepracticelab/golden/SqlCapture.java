package com.sauter001.hibernatepracticelab.golden;

import org.hibernate.resource.jdbc.spi.StatementInspector;

import java.util.ArrayList;
import java.util.List;

/**
 * 하이버네이트가 JDBC로 보내기 직전의 SQL을 가로채 모은다.
 * hibernate.session_factory.statement_inspector에 클래스 이름으로 등록해서 쓴다.
 */
public class SqlCapture implements StatementInspector {

    private static final List<String> captured = new ArrayList<>();

    @Override
    public String inspect(String sql) {
        synchronized (captured) {
            captured.add(sql);
        }
        return sql;
    }

    public static void clear() {
        synchronized (captured) {
            captured.clear();
        }
    }

    public static List<String> drain() {
        synchronized (captured) {
            List<String> result = List.copyOf(captured);
            captured.clear();
            return result;
        }
    }
}
