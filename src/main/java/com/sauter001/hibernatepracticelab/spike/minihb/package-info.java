/**
 * minihb: JPQL과 비슷한 미니 언어를 SQL로 번역하는 컴파일러 (hibernate-build-v1).
 *
 * 프론트엔드 3개(hql, builder, derived)가 QM 하나로 모이고, 렌더러 2개(render)로 갈라진다.
 * 컴파일 산출물은 SQL 문자열과 결과 조립 계획(results) 두 가지다. CompiledQuery가 둘을 묶는다.
 *
 * 금지 사항 (2.6): 파서 생성기 금지, 중간 표현 우회 금지, 막히기 전에 하이버네이트 소스 열기 금지,
 * 예외 처리와 검증은 IllegalStateException 한 줄로 끝낸다.
 * 접두사는 Qm으로 통일한다. Sqm으로 짓지 않는다 (2.3).
 */
package com.sauter001.hibernatepracticelab.spike.minihb;
