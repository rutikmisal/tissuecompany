package com.tissue.tissuecompany.service;

import com.tissue.tissuecompany.entity.TissueOrder;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ExcelExportService {

    private static final String[] HEADERS = {
        "Order ID", "Customer Token", "Customer Name", "Customer Email", "Customer Mobile",
        "Product Name", "Quantity (Pieces)", "Total Price ($)", "Unit Cost ($)", "Total Cost ($)", "Net Profit ($)", 
        "Order Date", "Delivery Date", "Delivery Status"
    };

    public ByteArrayInputStream exportOrdersToExcel(List<TissueOrder> orders, String titleName) {
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            XSSFSheet sheet = workbook.createSheet("Financial & Order Report");

            // Enable grid lines explicitly
            sheet.setDisplayGridlines(true);

            // Palette Definition
            DefaultIndexedColorMap colorMap = new DefaultIndexedColorMap();
            XSSFColor colorTitle = new XSSFColor(new java.awt.Color(79, 70, 229), colorMap); // Indigo
            XSSFColor colorHeader = new XSSFColor(new java.awt.Color(30, 41, 59), colorMap); // Slate Navy
            XSSFColor colorZebra = new XSSFColor(new java.awt.Color(248, 250, 252), colorMap); // Soft Gray/Blue
            XSSFColor colorSummary = new XSSFColor(new java.awt.Color(241, 245, 249), colorMap); // Soft Accent Gray
            XSSFColor colorBorder = new XSSFColor(new java.awt.Color(226, 232, 240), colorMap); // Slate Border

            // Cell Styles
            CellStyle cellStyle = workbook.createCellStyle();
            cellStyle.setBorderBottom(BorderStyle.THIN);
            cellStyle.setBorderTop(BorderStyle.THIN);
            cellStyle.setBorderLeft(BorderStyle.THIN);
            cellStyle.setBorderRight(BorderStyle.THIN);
            cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // Zebra Row Style
            CellStyle zebraStyle = workbook.createCellStyle();
            zebraStyle.cloneStyleFrom(cellStyle);
            ((XSSFCellStyle) zebraStyle).setFillForegroundColor(colorZebra);
            zebraStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // Data Formats
            DataFormat format = workbook.createDataFormat();
            
            // Currency Formatting style
            CellStyle currencyStyle = workbook.createCellStyle();
            currencyStyle.cloneStyleFrom(cellStyle);
            currencyStyle.setDataFormat(format.getFormat("$#,##0.00"));
            
            CellStyle currencyZebraStyle = workbook.createCellStyle();
            currencyZebraStyle.cloneStyleFrom(zebraStyle);
            currencyZebraStyle.setDataFormat(format.getFormat("$#,##0.00"));

            // Centered Data style
            CellStyle centerStyle = workbook.createCellStyle();
            centerStyle.cloneStyleFrom(cellStyle);
            centerStyle.setAlignment(HorizontalAlignment.CENTER);

            CellStyle centerZebraStyle = workbook.createCellStyle();
            centerZebraStyle.cloneStyleFrom(zebraStyle);
            centerZebraStyle.setAlignment(HorizontalAlignment.CENTER);

            // Right-aligned qty
            CellStyle qtyStyle = workbook.createCellStyle();
            qtyStyle.cloneStyleFrom(cellStyle);
            qtyStyle.setAlignment(HorizontalAlignment.RIGHT);
            qtyStyle.setDataFormat(format.getFormat("#,##0"));

            CellStyle qtyZebraStyle = workbook.createCellStyle();
            qtyZebraStyle.cloneStyleFrom(zebraStyle);
            qtyZebraStyle.setAlignment(HorizontalAlignment.RIGHT);
            qtyZebraStyle.setDataFormat(format.getFormat("#,##0"));

            // Header Font & Style
            XSSFFont headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setColor(new XSSFColor(java.awt.Color.WHITE, colorMap));
            headerFont.setFontHeightInPoints((short) 11);
            headerFont.setFontName("Segoe UI");

            XSSFCellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);
            headerCellStyle.setFillForegroundColor(colorHeader);
            headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerCellStyle.setBorderBottom(BorderStyle.MEDIUM);
            headerCellStyle.setBorderTop(BorderStyle.THIN);
            headerCellStyle.setBorderLeft(BorderStyle.THIN);
            headerCellStyle.setBorderRight(BorderStyle.THIN);
            headerCellStyle.setAlignment(HorizontalAlignment.CENTER);
            headerCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // 1. Title Banner (Rows 0 & 1 merged)
            Row row0 = sheet.createRow(0);
            Row row1 = sheet.createRow(1);
            row0.setHeightInPoints(24);
            row1.setHeightInPoints(24);

            for (int c = 0; c < HEADERS.length; c++) {
                Cell cell = row0.createCell(c);
                row1.createCell(c);
                if (c == 0) {
                    cell.setCellValue(titleName);
                }
            }

            sheet.addMergedRegion(new CellRangeAddress(0, 1, 0, HEADERS.length - 1));
            XSSFCellStyle titleStyle = workbook.createCellStyle();
            titleStyle.setFillForegroundColor(colorTitle);
            titleStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);
            titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            
            XSSFFont titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setColor(new XSSFColor(java.awt.Color.WHITE, colorMap));
            titleFont.setFontHeightInPoints((short) 16);
            titleFont.setFontName("Segoe UI");
            titleStyle.setFont(titleFont);
            row0.getCell(0).setCellStyle(titleStyle);

            // 2. Metadata Area (Rows 3 & 4)
            CellStyle metaLabelStyle = workbook.createCellStyle();
            Font metaLabelFont = workbook.createFont();
            metaLabelFont.setBold(true);
            metaLabelFont.setFontHeightInPoints((short) 9);
            metaLabelFont.setColor(IndexedColors.GREY_80_PERCENT.getIndex());
            metaLabelStyle.setFont(metaLabelFont);

            CellStyle metaValStyle = workbook.createCellStyle();
            Font metaValFont = workbook.createFont();
            metaValFont.setFontHeightInPoints((short) 9);
            metaValStyle.setFont(metaValFont);

            Row row3 = sheet.createRow(3);
            row3.createCell(0).setCellValue("Report Type:");
            row3.getCell(0).setCellStyle(metaLabelStyle);
            row3.createCell(1).setCellValue("Revenue, Cost & Profitability Audit");
            row3.getCell(1).setCellStyle(metaValStyle);

            row3.createCell(4).setCellValue("Export Date:");
            row3.getCell(4).setCellStyle(metaLabelStyle);
            row3.createCell(5).setCellValue(java.time.LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            row3.getCell(5).setCellStyle(metaValStyle);

            Row row4 = sheet.createRow(4);
            row4.createCell(0).setCellValue("Generated By:");
            row4.getCell(0).setCellStyle(metaLabelStyle);
            row4.createCell(1).setCellValue("RM Premium Tissue Admin Portal");
            row4.getCell(1).setCellStyle(metaValStyle);

            row4.createCell(4).setCellValue("Scope:");
            row4.getCell(4).setCellStyle(metaLabelStyle);
            row4.createCell(5).setCellValue(orders.size() + " Orders Audited");
            row4.getCell(5).setCellStyle(metaValStyle);

            // 3. Header Row (Row 6)
            Row headerRow = sheet.createRow(6);
            headerRow.setHeightInPoints(28);
            for (int col = 0; col < HEADERS.length; col++) {
                Cell cell = headerRow.createCell(col);
                cell.setCellValue(HEADERS[col]);
                cell.setCellStyle(headerCellStyle);
            }

            // DateTime formatter
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            // 4. Data Rows (Row 7 onwards)
            int rowIdx = 7;
            for (int i = 0; i < orders.size(); i++) {
                TissueOrder order = orders.get(i);
                Row row = sheet.createRow(rowIdx++);
                row.setHeightInPoints(20);
                
                boolean isEven = (i % 2 == 0);
                CellStyle activeCell = isEven ? cellStyle : zebraStyle;
                CellStyle activeCenter = isEven ? centerStyle : centerZebraStyle;
                CellStyle activeCurrency = isEven ? currencyStyle : currencyZebraStyle;
                CellStyle activeQty = isEven ? qtyStyle : qtyZebraStyle;

                // Order ID
                Cell cell0 = row.createCell(0);
                cell0.setCellValue(order.getOrderId());
                cell0.setCellStyle(activeCenter);

                // Customer Token
                Cell cell1 = row.createCell(1);
                cell1.setCellValue(order.getCustomer() != null ? order.getCustomer().getTokenNumber() : "N/A");
                cell1.setCellStyle(activeCenter);

                // Customer Name
                Cell cell2 = row.createCell(2);
                cell2.setCellValue(order.getCustomer() != null ? order.getCustomer().getName() : "N/A");
                cell2.setCellStyle(activeCell);

                // Customer Email
                Cell cell3 = row.createCell(3);
                cell3.setCellValue(order.getCustomer() != null ? order.getCustomer().getEmail() : "N/A");
                cell3.setCellStyle(activeCell);

                // Customer Mobile
                Cell cell4 = row.createCell(4);
                cell4.setCellValue(order.getCustomer() != null ? order.getCustomer().getMobile() : "N/A");
                cell4.setCellStyle(activeCenter);

                // Product Name
                Cell cell5 = row.createCell(5);
                cell5.setCellValue(order.getProductName() != null ? order.getProductName() : "Premium Tissue");
                cell5.setCellStyle(activeCell);

                // Quantity
                Cell cell6 = row.createCell(6);
                cell6.setCellValue(order.getTissueQuantity() != null ? order.getTissueQuantity() : 0);
                cell6.setCellStyle(activeQty);

                // Total Sale Price ($)
                Cell cell7 = row.createCell(7);
                cell7.setCellValue(order.getTotalPrice() != null ? order.getTotalPrice() : 0.0);
                cell7.setCellStyle(activeCurrency);

                // Calculate estimated base cost of this product
                double unitCost = getUnitCostForProduct(order.getProductName(), order.getTotalPrice(), order.getTissueQuantity());
                
                // Unit Cost ($)
                Cell cell8 = row.createCell(8);
                cell8.setCellValue(unitCost);
                cell8.setCellStyle(activeCurrency);

                // Total Cost ($) = Quantity * Unit Cost
                Cell cell9 = row.createCell(9);
                cell9.setCellFormula("G" + rowIdx + "*I" + rowIdx);
                cell9.setCellStyle(activeCurrency);

                // Net Profit ($) = Total Price - Total Cost
                Cell cell10 = row.createCell(10);
                cell10.setCellFormula("H" + rowIdx + "-J" + rowIdx);
                cell10.setCellStyle(activeCurrency);

                // Order Date
                Cell cell11 = row.createCell(11);
                cell11.setCellValue(order.getOrderDate() != null ? order.getOrderDate().format(dateFormatter) : "N/A");
                cell11.setCellStyle(activeCenter);

                // Delivery Date
                Cell cell12 = row.createCell(12);
                cell12.setCellValue(order.getDeliveryDate() != null ? order.getDeliveryDate().format(dateFormatter) : "N/A");
                cell12.setCellStyle(activeCenter);

                // Status
                Cell cell13 = row.createCell(13);
                cell13.setCellValue(order.getDeliveryStatus() != null ? order.getDeliveryStatus() : "PENDING");
                cell13.setCellStyle(activeCenter);
            }

            // 5. Accounting Summary Card Row (if there are orders)
            if (!orders.isEmpty()) {
                int firstDataRow = 8; // Excel row 8
                int lastDataRow = rowIdx; // Excel row rowIdx (since rowIdx was already post-incremented)

                Row summaryRow = sheet.createRow(rowIdx);
                summaryRow.setHeightInPoints(24);

                XSSFCellStyle summaryStyle = workbook.createCellStyle();
                summaryStyle.setFillForegroundColor(colorSummary);
                summaryStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
                summaryStyle.setBorderTop(BorderStyle.THIN);
                summaryStyle.setBorderBottom(BorderStyle.DOUBLE); // Accounting double underline
                summaryStyle.setVerticalAlignment(VerticalAlignment.CENTER);

                XSSFFont summaryFont = workbook.createFont();
                summaryFont.setBold(true);
                summaryFont.setFontHeightInPoints((short) 11);
                summaryFont.setFontName("Segoe UI");
                summaryStyle.setFont(summaryFont);

                // Empty padding cells styled with gray bg
                for (int c = 0; c < HEADERS.length; c++) {
                    summaryRow.createCell(c).setCellStyle(summaryStyle);
                }

                // Label in first column
                Cell labelCell = summaryRow.getCell(0);
                labelCell.setCellValue("TOTALAUDITED VALUES");
                sheet.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 0, 5));
                
                XSSFCellStyle labelStyle = workbook.createCellStyle();
                labelStyle.cloneStyleFrom(summaryStyle);
                labelStyle.setAlignment(HorizontalAlignment.RIGHT);
                labelCell.setCellStyle(labelStyle);

                // Total Quantity Sum
                Cell sumQty = summaryRow.getCell(6);
                sumQty.setCellFormula("SUM(G" + firstDataRow + ":G" + lastDataRow + ")");
                XSSFCellStyle summaryQtyStyle = workbook.createCellStyle();
                summaryQtyStyle.cloneStyleFrom(summaryStyle);
                summaryQtyStyle.setAlignment(HorizontalAlignment.RIGHT);
                summaryQtyStyle.setDataFormat(format.getFormat("#,##0"));
                sumQty.setCellStyle(summaryQtyStyle);

                // Total Revenue Sum
                Cell sumRev = summaryRow.getCell(7);
                sumRev.setCellFormula("SUM(H" + firstDataRow + ":H" + lastDataRow + ")");
                XSSFCellStyle summaryCurrencyStyle = workbook.createCellStyle();
                summaryCurrencyStyle.cloneStyleFrom(summaryStyle);
                summaryCurrencyStyle.setAlignment(HorizontalAlignment.RIGHT);
                summaryCurrencyStyle.setDataFormat(format.getFormat("$#,##0.00"));
                sumRev.setCellStyle(summaryCurrencyStyle);

                // Average Unit Cost
                Cell avgCost = summaryRow.getCell(8);
                avgCost.setCellFormula("AVERAGE(I" + firstDataRow + ":I" + lastDataRow + ")");
                avgCost.setCellStyle(summaryCurrencyStyle);

                // Total Cost Sum
                Cell sumCost = summaryRow.getCell(9);
                sumCost.setCellFormula("SUM(J" + firstDataRow + ":J" + lastDataRow + ")");
                sumCost.setCellStyle(summaryCurrencyStyle);

                // Total Net Profit Sum
                Cell sumProfit = summaryRow.getCell(10);
                sumProfit.setCellFormula("SUM(K" + firstDataRow + ":K" + lastDataRow + ")");
                sumProfit.setCellStyle(summaryCurrencyStyle);

                // Profit Margin Percent card Row
                rowIdx++;
                Row marginRow = sheet.createRow(rowIdx);
                marginRow.setHeightInPoints(22);
                
                for (int c = 0; c < HEADERS.length; c++) {
                    marginRow.createCell(c).setCellStyle(summaryStyle);
                }
                
                Cell marginLabel = marginRow.getCell(0);
                marginLabel.setCellValue("NET PROFIT MARGIN (%)");
                sheet.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 0, 9));
                
                XSSFCellStyle marginLabelStyle = workbook.createCellStyle();
                marginLabelStyle.cloneStyleFrom(summaryStyle);
                marginLabelStyle.setAlignment(HorizontalAlignment.RIGHT);
                marginLabel.setCellStyle(marginLabelStyle);
                
                Cell marginVal = marginRow.getCell(10);
                // Profit margin formula = Total Net Profit (Col K) / Total Revenue (Col H)
                int summaryRowExcel = rowIdx; // 1-based index is rowIdx + 1, which corresponds to the summary row
                marginVal.setCellFormula("K" + summaryRowExcel + "/H" + summaryRowExcel);
                
                XSSFCellStyle summaryMarginValStyle = workbook.createCellStyle();
                summaryMarginValStyle.cloneStyleFrom(summaryStyle);
                summaryMarginValStyle.setAlignment(HorizontalAlignment.RIGHT);
                summaryMarginValStyle.setDataFormat(format.getFormat("0.00%"));
                marginVal.setCellStyle(summaryMarginValStyle);
            }

            // Auto-size columns to look spectacular
            for (int col = 0; col < HEADERS.length; col++) {
                sheet.autoSizeColumn(col);
                // add padding
                sheet.setColumnWidth(col, sheet.getColumnWidth(col) + 1000);
            }

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException("Fail to audit & export data to Excel file: " + e.getMessage());
        }
    }

    private double getUnitCostForProduct(String productName, Double totalPrice, Integer quantity) {
        if (productName == null) return 0.0;
        String lower = productName.toLowerCase();
        double baseCost = 0.0;
        if (lower.contains("facial") || lower.contains("premium soft tissues")) {
            baseCost = 7.50;
        } else if (lower.contains("kitchen") || lower.contains("standard 2-ply")) {
            baseCost = 4.00;
        } else if (lower.contains("restaurant") || lower.contains("table napkins")) {
            baseCost = 20.00;
        } else if (lower.contains("wet wipes")) {
            baseCost = 2.00;
        } else if (lower.contains("hand towel")) {
            baseCost = 12.00;
        } else if (lower.contains("pocket")) {
            baseCost = 1.50;
        } else if (lower.contains("24x24") || lower.contains("24 x 24")) {
            baseCost = 1.00;
        } else if (lower.contains("14x14") || lower.contains("14 x 14")) {
            baseCost = 0.60;
        } else if (lower.contains("20x20") || lower.contains("20 x 20")) {
            baseCost = 0.80;
        } else if (lower.contains("custom") || lower.contains("logo")) {
            baseCost = 22.00;
        } else {
            // fallback: cost is roughly 45% of retail unit price
            if (totalPrice != null && quantity != null && quantity > 0) {
                baseCost = (totalPrice / quantity) * 0.45;
            } else {
                baseCost = 5.00;
            }
        }
        return baseCost;
    }
}
