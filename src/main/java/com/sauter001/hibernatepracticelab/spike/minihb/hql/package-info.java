/**
 * 문자열 프론트엔드. Lexer, Token, Parser, SyntaxTree.
 *
 * 단계 1. 재귀 하강으로 손으로 쓴다. 구문 트리에는 타입 정보를 넣지 않는다.
 * 하이버네이트 대응: HqlParser (ANTLR 생성), ANTLR 파스 트리.
 * 구문 트리를 QM으로 올리는 코드의 대응: SemanticQueryBuilder (단계 2)
 */
package com.sauter001.hibernatepracticelab.spike.minihb.hql;
