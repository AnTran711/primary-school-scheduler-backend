package com.antran.primary_school_scheduler.entity.listener;

import com.antran.primary_school_scheduler.entity.BaseEntity;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import jakarta.persistence.PrePersist;

public class TenantListener {

    @PrePersist
    public void setTenantId(Object entity) {
        if (entity instanceof BaseEntity) {
            String userId = SecurityUtils.getCurrentUserId();
            if (userId != null) {
                ((BaseEntity) entity).setTenantId(userId);
            }
        }
    }
}
