package com.waras.product_service.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.waras.product_service.dto.request.EmailRequest;
import com.waras.product_service.entity.Product;
import com.waras.product_service.service.EmailClientService;
import com.waras.product_service.service.ProductService;
import com.waras.product_service.service.SchedulerService;

@Service
public class SchedulerServiceImpl implements SchedulerService {
    @Autowired private ProductService productService;
    @Autowired private EmailClientService emailClientService;

    @Override
    @Scheduled(fixedDelay = 10000)
    public void sendStockReportEmail() {
        List<Product> products = productService.getAll();

        final String header = "<h1>List stok barang saat ini</h1>";
        final Map<String, String> tableHeader = Map.of(
            "id", "ID Barang",
            "nama", "Nama Barang",
            "stok", "Stok"
        );

        String body = header;
        StringBuilder table = new StringBuilder();
  
        table.append("<table border='1'>");
        table.append("<thead>");
        table.append("<tr>");
        table.append("<th>").append(tableHeader.get("id")).append("</th>");
        table.append("<th>").append(tableHeader.get("nama")).append("</th>");
        table.append("<th>").append(tableHeader.get("stok")).append("</th>");
        table.append("</tr>");
        table.append("</thead>");

        table.append("<tbody>");
        for (Product product : products) {
            table.append("<tr>");
            table.append("<td>").append(product.getId().toString()).append("</td>");
            table.append("<td>").append(product.getName()).append("</td>");
            table.append("<td>").append(product.getStock().toString()).append("</td>");
            table.append("</tr>");
        }
        table.append("</tbody></table>");

        EmailRequest request = new EmailRequest(
            "Product Stock Report",
            "faiqemilzzz@gmail.com",
            "nbzk dkvx tmig rnwy",
            "faiqemilzzz@gmail.com",
            body + table.toString()
        );

        System.out.println("Send email");
        emailClientService.sendEmail(request);
    }
}
