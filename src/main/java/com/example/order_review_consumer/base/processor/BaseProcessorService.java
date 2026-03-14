package com.example.order_review_consumer.base.processor;

import com.example.order_review_consumer.base.helper.ProcessorDataContext;
import com.example.order_review_consumer.base.models.BaseRequestModel;

import java.util.Map;

public interface BaseProcessorService<T extends BaseRequestModel> {
    ProcessorDataContext process(T request, Map<String, Object> context);
}
