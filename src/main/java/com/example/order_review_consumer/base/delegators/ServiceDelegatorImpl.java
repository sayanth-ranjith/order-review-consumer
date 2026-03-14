package com.example.order_review_consumer.base.delegators;

import com.example.order_review_consumer.base.models.BaseRequestModel;
import com.example.order_review_consumer.base.processor.BaseProcessorService;
import com.example.order_review_consumer.base.type.GeneralReferenceType;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class ServiceDelegatorImpl implements ServiceDelegator {
    private final ApplicationContext applicationContext;

    public ServiceDelegatorImpl(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends BaseRequestModel> BaseProcessorService<T> delegateService(GeneralReferenceType type, T request) throws RuntimeException{
        BaseProcessorService<T> bean = (BaseProcessorService<T>) applicationContext.getBean(type.getType());
        if (bean != null) {
            return bean;
        }
        return null;
    }
}
