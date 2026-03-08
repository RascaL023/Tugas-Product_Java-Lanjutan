package com.waras.product_service.service;

import org.springframework.stereotype.Service;

@Service
public interface SchedulerService {
    void sendStockReportEmail();
}
