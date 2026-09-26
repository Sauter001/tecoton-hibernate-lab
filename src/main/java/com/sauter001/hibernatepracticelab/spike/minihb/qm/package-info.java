/**
 * 중간 표현 QM (Query Model). QmSelect, QmFrom, QmPath, QmExpr&lt;T&gt;, QmComparison, QmParam&lt;T&gt;.
 *
 * 단계 2. 타입이 박힌 노드. 묵시적 조인을 어디에 둘지가 이 단계의 벽이다.
 * 단계 8 절대 규칙: 상속 전략을 바꿀 때 이 패키지는 한 줄도 바꾸지 않는다.
 * 하이버네이트 대응: org.hibernate.query.sqm.tree.*
 */
package com.sauter001.hibernatepracticelab.spike.minihb.qm;
