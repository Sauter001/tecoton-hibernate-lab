package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
// 하이버네이트 7.4는 SINGLE_TABLE 자식의 @Table을 무시하지 않고 부팅을 막는다(AnnotationException).
// @Table 없이도 기본 네이밍 전략이 테이블 이름을 slot_waiting로 만들어서, 전략 한 줄만 바꾸는 방식이 그대로 유지된다.
@DiscriminatorValue("WAITING")
public class SlotWaiting extends SlotClaim {

    private LocalDateTime createdAt;

    protected SlotWaiting() {
    }
}
