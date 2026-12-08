package com.fantasyleague.fantasyleague.dto;

import java.util.List;

public record BusinessValidationErrorResponse(
        int status,
        String error,
        List<String> errors
) {}
