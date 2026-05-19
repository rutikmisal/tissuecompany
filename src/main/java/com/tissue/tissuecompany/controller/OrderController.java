package com.tissue.tissuecompany.controller;

import com.tissue.tissuecompany.entity.TissueOrder;
import com.tissue.tissuecompany.service.OrderService;
import com.tissue.tissuecompany.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private InvoiceService invoiceService;

    @PostMapping("/create")
    public TissueOrder createOrder(@RequestBody com.tissue.tissuecompany.dto.OrderRequestDTO orderRequestDTO) {
        return orderService.createOrder(orderRequestDTO);
    }

    @GetMapping("/all")
    public List<TissueOrder> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/customer/{token}")
    public List<TissueOrder> getOrdersByToken(@PathVariable String token) {
        return orderService.getOrdersByToken(token);
    }

    @GetMapping("/download-invoice/{orderId}")
    public ResponseEntity<InputStreamResource> downloadInvoice(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId)
                .map(order -> {
                    ByteArrayInputStream bis = invoiceService.generateInvoice(order);
                    HttpHeaders headers = new HttpHeaders();
                    headers.add("Content-Disposition", "attachment; filename=invoice_" + orderId + ".pdf");

                    return ResponseEntity
                            .ok()
                            .headers(headers)
                            .contentType(MediaType.APPLICATION_PDF)
                            .body(new InputStreamResource(bis));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/review/{orderId}")
    public ResponseEntity<TissueOrder> submitReview(
            @PathVariable Long orderId,
            @RequestParam Integer rating,
            @RequestParam String comment) {
        return orderService.submitReview(orderId, rating, comment)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}