package com.tissue.tissuecompany.controller;

import com.tissue.tissuecompany.entity.Customer;
import com.tissue.tissuecompany.entity.TissueOrder;
import com.tissue.tissuecompany.service.CustomerService;
import com.tissue.tissuecompany.service.OrderService;
import com.tissue.tissuecompany.service.ExcelExportService;
import com.tissue.tissuecompany.entity.ProductStatus;
import com.tissue.tissuecompany.repository.ProductStatusRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private ExcelExportService excelExportService;

    @Autowired
    private ProductStatusRepository productStatusRepository;

    // Get all customers
    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    // Get all orders
    @GetMapping("/orders")
    public ResponseEntity<List<TissueOrder>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // Dashboard Summary
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> dashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalCustomers", customerService.getAllCustomers().size());
        data.put("totalOrders", orderService.getAllOrders().size());
        return ResponseEntity.ok(data);
    }

    // Update Delivery Status
    @PutMapping("/order/status/{id}")
    public ResponseEntity<String> updateStatus(@PathVariable Long id, @RequestParam String status) {
        boolean updated = orderService.updateOrderStatus(id, status);
        if (updated) {
            return ResponseEntity.ok("Order Status Updated Successfully");
        } else {
            return ResponseEntity.status(404).body("Order Not Found");
        }
    }

    private void saveBytesLocally(String filename, byte[] bytes) {
        try {
            java.io.File directory = new java.io.File("exports");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            java.io.File file = new java.io.File(directory, filename);
            try (java.io.FileOutputStream fos = new java.io.FileOutputStream(file)) {
                fos.write(bytes);
            }
            System.out.println("Excel file saved locally to: " + file.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("Failed to save local Excel copy: " + e.getMessage());
        }
    }

    // Export Daily Orders Excel
    @GetMapping("/orders/export/daily")
    public ResponseEntity<InputStreamResource> exportDailyOrders() {
        List<TissueOrder> orders = orderService.getDailyOrders();
        String filename = "daily_orders_" + java.time.LocalDate.now() + ".xlsx";
        String titleName = "RM Premium Tissue Industries - Daily Orders (" + java.time.LocalDate.now() + ")";
        
        java.io.ByteArrayInputStream in = excelExportService.exportOrdersToExcel(orders, titleName);
        byte[] bytes;
        try {
            bytes = in.readAllBytes();
            saveBytesLocally(filename, bytes);
        } catch (Exception e) {
            bytes = new byte[0];
        }
        
        InputStreamResource file = new InputStreamResource(new java.io.ByteArrayInputStream(bytes));

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
            .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
            .body(file);
    }

    // Export Monthly Orders Excel
    @GetMapping("/orders/export/monthly")
    public ResponseEntity<InputStreamResource> exportMonthlyOrders() {
        List<TissueOrder> orders = orderService.getMonthlyOrders();
        java.time.LocalDate today = java.time.LocalDate.now();
        String monthStr = today.getYear() + "_" + String.format("%02d", today.getMonthValue());
        String filename = "monthly_orders_" + monthStr + ".xlsx";
        String titleName = "RM Premium Tissue Industries - Monthly Orders (" + today.getMonth().name() + " " + today.getYear() + ")";
        
        java.io.ByteArrayInputStream in = excelExportService.exportOrdersToExcel(orders, titleName);
        byte[] bytes;
        try {
            bytes = in.readAllBytes();
            saveBytesLocally(filename, bytes);
        } catch (Exception e) {
            bytes = new byte[0];
        }
        
        InputStreamResource file = new InputStreamResource(new java.io.ByteArrayInputStream(bytes));

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
            .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
            .body(file);
    }

    // Get all product statuses
    @GetMapping("/products/status")
    public ResponseEntity<List<ProductStatus>> getProductStatuses() {
        return ResponseEntity.ok(productStatusRepository.findAll());
    }

    // Update product stock status
    @PostMapping("/product/status/{id}")
    public ResponseEntity<ProductStatus> updateProductStatus(@PathVariable Long id, @RequestParam boolean outOfStock) {
        ProductStatus status = productStatusRepository.findById(id)
            .orElse(new ProductStatus(id, false));
        status.setOutOfStock(outOfStock);
        return ResponseEntity.ok(productStatusRepository.save(status));
    }
}