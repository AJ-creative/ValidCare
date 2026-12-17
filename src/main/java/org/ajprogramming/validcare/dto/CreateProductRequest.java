package org.ajprogramming.validcare.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

@Entity
public record CreateProductRequest(@Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id, @NotBlank String name, @NotBlank String sku, @NotBlank String brandName, @NotNull @Positive Integer shelfLifeDays, Instant createdAt) {
}
