package com.back.global.jpa.entity;

import com.back.global.globalConfig.GlobalConfig;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
// 모든 엔티티들의 조상
public abstract class BaseEntity {
    public abstract int getId();

    public abstract LocalDateTime getCreateDate();

    public abstract LocalDateTime getModifyDate();

    public String getModelTypeCode() {
        return this.getClass().getSimpleName();
    }

    public void publish() {
        GlobalConfig.getEventPublisher().publish(this);
    }

    public void publish(Object event) {
        GlobalConfig.getEventPublisher().publish(event);
    }
}