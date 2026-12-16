package com.petmatch.mini.api.mapper;

import org.springframework.stereotype.Component;
import com.petmatch.mini.api.dto.SupportRequestRequest;
import com.petmatch.mini.api.dto.SupportRequestResponse;
import com.petmatch.mini.dto.SupportRequestForm;
import com.petmatch.mini.model.SupportRequest;

@Component
public class SupportRequestApiMapper {

    public SupportRequestForm toForm(SupportRequestRequest request) {
        SupportRequestForm form = new SupportRequestForm();
        form.setType(request.type());
        form.setDescription(request.description());
        return form;
    }

    public SupportRequestResponse toResponse(
        SupportRequest request,
        long petId
    ) {
        return new SupportRequestResponse(
            request.getId(),
            petId,
            request.getType(),
            request.getDescription(),
            request.getStatus()
        );
    }
}