package org.ajprogramming.validcare.dto;

public record ProductResponse(String brandName, java.time.Instant createdAt, Long id, String name,
                              Integer shelfLifeDays, String sku) {
}
