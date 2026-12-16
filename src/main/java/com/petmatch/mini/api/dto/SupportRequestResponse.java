package com.petmatch.mini.api.dto;

import com.petmatch.mini.model.RequestStatus;
import com.petmatch.mini.model.SupportType;

public record SupportRequestResponse(
    Long id,
    Long petId,
    SupportType type,
    String description,
    RequestStatus status
) {
}