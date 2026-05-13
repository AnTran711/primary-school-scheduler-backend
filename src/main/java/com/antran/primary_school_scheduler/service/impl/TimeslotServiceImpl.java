package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.TimeslotRequest;
import com.antran.primary_school_scheduler.dto.response.TimeslotResponse;
import com.antran.primary_school_scheduler.mapper.TimeslotMapper;
import com.antran.primary_school_scheduler.repository.TimeslotRepository;
import com.antran.primary_school_scheduler.service.TimeslotService;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TimeslotServiceImpl implements TimeslotService {
    TimeslotRepository timeslotRepository;
    TimeslotMapper timeslotMapper;

    @Override
    @Transactional
    public TimeslotResponse createTimeslot(TimeslotRequest request) {
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimeslotResponse> getTimeslots() {
        String tenantId = SecurityUtils.getCurrentUserId();
        return timeslotMapper.toTimeslotResponseList(timeslotRepository.findAllByTenantId(tenantId));
    }

    @Override
    @Transactional
    public void deleteTimeslot(String id) {
        timeslotRepository.deleteById(id);
    }
}
