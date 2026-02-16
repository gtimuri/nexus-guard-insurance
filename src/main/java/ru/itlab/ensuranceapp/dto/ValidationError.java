package ru.itlab.ensuranceapp.dto;

public record ValidationError(
        String errorCode,
        String description
) {}
