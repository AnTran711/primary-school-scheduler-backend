package com.antran.primary_school_scheduler.repository;

import com.antran.primary_school_scheduler.entity.Timeslot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimeslotRepository extends JpaRepository<Timeslot, String> {
    List<Timeslot> findAllByTenantId(String tenantId);
}
