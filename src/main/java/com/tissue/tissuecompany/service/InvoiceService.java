package com.tissue.tissuecompany.service;

import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.tissue.tissuecompany.entity.TissueOrder;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Date;

@Service
public class InvoiceService {

    public ByteArrayInputStream generateInvoice(TissueOrder order) {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Fonts
            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 24, new Color(37, 99, 235));
            Font fontSubtitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, Color.GRAY);
            Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.WHITE);
            Font fontNormal = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);
            Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.BLACK);

            // Header Table
            PdfPTable headerTable = new PdfPTable(2);
            headerTable.setWidthPercentage(100);
            headerTable.setWidths(new float[]{3, 1});

            PdfPCell companyCell = new PdfPCell(new Paragraph("RM PREMIUM TISSUE INDUSTRIES", fontTitle));
            companyCell.setBorder(Rectangle.NO_BORDER);
            headerTable.addCell(companyCell);

            PdfPCell invoiceLabelCell = new PdfPCell(new Paragraph("INVOICE", fontSubtitle));
            invoiceLabelCell.setBorder(Rectangle.NO_BORDER);
            invoiceLabelCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            headerTable.addCell(invoiceLabelCell);

            document.add(headerTable);
            document.add(new Paragraph("Premium Hygiene Solutions", FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY)));
            document.add(Chunk.NEWLINE);

            // Customer & Order Info Table
            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(100);
            infoTable.setSpacingBefore(10);

            // Customer Info
            PdfPCell billToCell = new PdfPCell();
            billToCell.setBorder(Rectangle.NO_BORDER);
            billToCell.addElement(new Paragraph("BILL TO:", fontBold));
            billToCell.addElement(new Paragraph(order.getCustomer().getName(), fontNormal));
            billToCell.addElement(new Paragraph(order.getCustomer().getEmail(), fontNormal));
            billToCell.addElement(new Paragraph(order.getCustomer().getMobile(), fontNormal));
            infoTable.addCell(billToCell);

            // Order Info
            PdfPCell orderInfoCell = new PdfPCell();
            orderInfoCell.setBorder(Rectangle.NO_BORDER);
            orderInfoCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            orderInfoCell.addElement(new Paragraph("Invoice #: INV-" + order.getOrderId(), fontNormal));
            orderInfoCell.addElement(new Paragraph("Date: " + new Date().toString(), fontNormal));
            orderInfoCell.addElement(new Paragraph("Status: " + order.getDeliveryStatus(), fontNormal));
            infoTable.addCell(orderInfoCell);

            document.add(infoTable);
            document.add(Chunk.NEWLINE);

            // Items Table
            PdfPTable itemTable = new PdfPTable(4);
            itemTable.setWidthPercentage(100);
            itemTable.setWidths(new float[]{4, 1, 1, 1});

            // Table Headers
            String[] headers = {"Product Description", "Qty", "Unit Price", "Total"};
            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Paragraph(header, fontHeader));
                cell.setBackgroundColor(new Color(37, 99, 235));
                cell.setPadding(8);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                itemTable.addCell(cell);
            }

            // Table Body
            itemTable.addCell(new PdfPCell(new Paragraph(order.getProductName() != null ? order.getProductName() : "Premium Soft Tissue", fontNormal)));
            
            PdfPCell qtyCell = new PdfPCell(new Paragraph(String.valueOf(order.getTissueQuantity()), fontNormal));
            qtyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            itemTable.addCell(qtyCell);

            double unitPrice = order.getTotalPrice() / order.getTissueQuantity();
            PdfPCell priceCell = new PdfPCell(new Paragraph("$" + String.format("%.2f", unitPrice), fontNormal));
            priceCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            itemTable.addCell(priceCell);

            PdfPCell totalCell = new PdfPCell(new Paragraph("$" + String.format("%.2f", order.getTotalPrice()), fontNormal));
            totalCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            itemTable.addCell(totalCell);

            document.add(itemTable);

            // Totals
            PdfPTable totalTable = new PdfPTable(2);
            totalTable.setWidthPercentage(40);
            totalTable.setHorizontalAlignment(Element.ALIGN_RIGHT);
            totalTable.setSpacingBefore(20);

            PdfPCell totalLabel = new PdfPCell(new Paragraph("GRAND TOTAL:", fontBold));
            totalLabel.setBorder(Rectangle.NO_BORDER);
            totalTable.addCell(totalLabel);

            PdfPCell totalVal = new PdfPCell(new Paragraph("$" + String.format("%.2f", order.getTotalPrice()), fontTitle));
            totalVal.setBorder(Rectangle.NO_BORDER);
            totalVal.setHorizontalAlignment(Element.ALIGN_RIGHT);
            totalTable.addCell(totalVal);

            document.add(totalTable);

            // Footer
            document.add(new Paragraph("\n\n\n"));
            Paragraph footer = new Paragraph("Thank you for your business! For any queries, contact support@rmpremiumtissue.com", fontNormal);
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
