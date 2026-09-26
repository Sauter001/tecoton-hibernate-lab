/**
 * SQL 트리. SqlSelect, SqlTable, SqlJoin, SqlColumn, SqlPredicate.
 *
 * 단계 5. 이 층을 둘지 말지는 직접 정한다. 두지 않으면 단계 7에서 돌아오게 된다.
 * 하이버네이트 대응: org.hibernate.sql.ast.tree.*, QM을 내리는 코드는 StandardSqmTranslator
 */
package com.sauter001.hibernatepracticelab.spike.minihb.sql;
