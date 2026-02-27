package com.sentinel.ssp.DTO;

import java.math.BigDecimal;

public record ProductCreateRequest(  // estabelece o que os campos para insert de um product
        String name,
        String url,
        BigDecimal targetPrice,
        String notificationEmail
) {}
