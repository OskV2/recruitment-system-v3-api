package com.szponty.recruitment_system.interview.DTO;

import com.szponty.recruitment_system.interview.model.InterviewStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record InterviewResponse(
        UUID id,
        InterviewRecruiterResponse recruiter,
        LocalDateTime scheduledStart,
        LocalDateTime scheduledEnd,
        InterviewStatus status,
        String location,
        String meetingUrl,
        String notes,
        boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
