package com.antran.primary_school_scheduler.entity;

import com.antran.primary_school_scheduler.entity.listener.TenantListener;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@MappedSuperclass
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@EntityListeners(TenantListener.class)
public abstract class BaseEntity {

    @Column(name = "tenant_id", updatable = false)
    String tenantId;
}
