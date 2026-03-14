package com.example.order_review_consumer.base.delegators;

import com.example.order_review_consumer.base.models.BaseRequestModel;
import com.example.order_review_consumer.base.processor.BaseProcessorService;
import com.example.order_review_consumer.base.type.GeneralReferenceType;
import org.springframework.stereotype.Service;

/***
 * ServiceDelegator is an interface that defines a method for delegating service processing based on a given type and request.
 * It allows for dynamic delegation of services without the need for hardcoding specific service implementations.
 * @author [Sayanth P V]
 */

@Service
public interface ServiceDelegator {
    <T extends BaseRequestModel> BaseProcessorService<T> delegateService(GeneralReferenceType type, T request);
}
