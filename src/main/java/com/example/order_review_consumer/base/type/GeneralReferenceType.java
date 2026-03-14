package com.example.order_review_consumer.base.type;

import java.util.Optional;

public interface GeneralReferenceType {
    String getType();

    Optional<?> findByType(String type);
}
