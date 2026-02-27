package com.sentinel.ssp.DTO;

import com.sentinel.ssp.enums.ProductStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponse(   // a api devolvestop
        Long id,
        String name,
        String url,
        BigDecimal targetPrice,
        String notificationEmail,
        ProductStatus status,
        Instant createdAt,
        Instant updatedAt
) {}