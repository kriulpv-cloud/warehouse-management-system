package com.example.website.services;

import com.example.website.models.OrganizationSettings;
import com.example.website.models.Receipt;
import com.example.website.models.Transfer;
import com.example.website.models.WriteOff;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Service
public class ExcelGenerationServiceImpl implements ExcelGenerationService {
    
    private static final String DOCUMENTS_PATH = "docs/";
    
    @Autowired
    private OrganizationSettingsService organizationSettingsService;
    
    // ==================== ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ ====================
    
    private String fixEncodingIssue(String text) {
        if (text == null) return "";
        
        String fixed = text;
        
        // Богус
        if (fixed.contains("огус") && !fixed.contains("Богус")) {
            fixed = fixed.replace("огус", "Богус");
        }
        
        // Краснодар
        if (fixed.contains("раснодар") && !fixed.contains("Краснодар")) {
            fixed = fixed.replace("раснодар", "Краснодар");
        }
        
        // Алика
        if (fixed.contains("лика") && !fixed.contains("Алика")) {
            fixed = fixed.replace("лика", "Алика");
        }
        
        // Александровна
        if (fixed.contains("лександровна") && !fixed.contains("Александровна")) {
            fixed = fixed.replace("лександровна", "Александровна");
        }
        
        return fixed;
    }

    
    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 11);
        font.setFontName("Times New Roman");
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(true);
        return style;
    }
    
    private CellStyle createBorderedStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setFontHeightInPoints((short) 10);
        font.setFontName("Times New Roman");
        style.setFont(font);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(true);
        return style;
    }
    
    private CellStyle createBoldBorderedStyle(Workbook workbook) {
        CellStyle style = createBorderedStyle(workbook);
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 10);
        font.setFontName("Times New Roman");
        style.setFont(font);
        return style;
    }
    
    private CellStyle createLeftAlignedStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setFontHeightInPoints((short) 10);
        font.setFontName("Times New Roman");
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(true);
        return style;
    }
    
    private CellStyle createRightAlignedStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setFontHeightInPoints((short) 9);
        font.setFontName("Times New Roman");
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.RIGHT);
        style.setVerticalAlignment(VerticalAlignment.TOP);
        style.setWrapText(true);
        return style;
    }
    
    private void createCell(Row row, int column, String value, CellStyle style) {
        Cell cell = row.createCell(column);
        cell.setCellValue(value != null ? value : "");
        if (style != null) {
            cell.setCellStyle(style);
        }
    }

    
    // ==================== ГЕНЕРАЦИЯ ТОРГ-1 ====================
    
    @Override
    public String generateTorg1(Receipt receipt) {
        try {
            Optional<OrganizationSettings> optionalSettings = organizationSettingsService.getSettings();
            OrganizationSettings settings = optionalSettings.orElse(new OrganizationSettings());
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("ТОРГ-1");
            
            // Стили
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle borderedStyle = createBorderedStyle(workbook);
            CellStyle boldBorderedStyle = createBoldBorderedStyle(workbook);
            CellStyle leftAlignedStyle = createLeftAlignedStyle(workbook);
            CellStyle rightAlignedStyle = createRightAlignedStyle(workbook);
            
            int rowNum = 0;
            
            // ========== СТРАНИЦА 1 ==========
            
            // Строка 1: Правый верхний угол - "Унифицированная форма № ТОРГ-1"
            Row row0 = sheet.createRow(rowNum++);
            row0.setHeightInPoints(30);
            createCell(row0, 8, "Унифицированная форма № ТОРГ-1", rightAlignedStyle);
            createCell(row0, 9, "Утверждена постановлением Госкомстата", rightAlignedStyle);
            
            Row row1 = sheet.createRow(rowNum++);
            createCell(row1, 9, "России от 25.12.98 № 132", rightAlignedStyle);
            
            rowNum++; // Пустая строка
            
            // Код форм
            Row row3 = sheet.createRow(rowNum++);
            createCell(row3, 8, "Код", boldBorderedStyle);
            
            Row row4 = sheet.createRow(rowNum++);
            createCell(row4, 7, "Форма по ОКУД", leftAlignedStyle);
            createCell(row4, 8, "0330213", borderedStyle);
            
            Row row5 = sheet.createRow(rowNum++);
            createCell(row5, 7, "по ОКПО", leftAlignedStyle);
            createCell(row5, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Организация
            Row orgRow = sheet.createRow(rowNum++);
            createCell(orgRow, 0, "Организация", leftAlignedStyle);
            String orgName = fixEncodingIssue(settings.getOrganizationName());
            createCell(orgRow, 1, orgName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            createCell(orgRow, 7, "Вид деятельности по ОКДП", leftAlignedStyle);
            createCell(orgRow, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Структурное подразделение
            Row structRow = sheet.createRow(rowNum++);
            createCell(structRow, 0, "Структурное подразделение", leftAlignedStyle);
            createCell(structRow, 1, "", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            
            rowNum++; // Пустая строка
            
            // Основание для составления акта
            Row baseRow = sheet.createRow(rowNum++);
            createCell(baseRow, 0, "Основание для составления акта", leftAlignedStyle);
            createCell(baseRow, 1, "приемка, расходование", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            createCell(baseRow, 7, "номер", leftAlignedStyle);
            createCell(baseRow, 8, "", borderedStyle);
            
            Row baseRow2 = sheet.createRow(rowNum++);
            createCell(baseRow2, 1, "(наименование, номер, дата)", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            createCell(baseRow2, 7, "дата", leftAlignedStyle);
            createCell(baseRow2, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Заголовок АКТ
            Row actTitleRow = sheet.createRow(rowNum++);
            actTitleRow.setHeightInPoints(20);
            createCell(actTitleRow, 0, "АКТ", headerStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            Row actSubtitleRow = sheet.createRow(rowNum++);
            actSubtitleRow.setHeightInPoints(20);
            createCell(actSubtitleRow, 0, "о приемке товаров", headerStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            rowNum++; // Пустая строка
            
            // Номер и дата
            Row numDateRow = sheet.createRow(rowNum++);
            createCell(numDateRow, 3, "Номер", leftAlignedStyle);
            createCell(numDateRow, 4, receipt.getId().toString(), borderedStyle);
            createCell(numDateRow, 5, "Дата", leftAlignedStyle);
            createCell(numDateRow, 6, receipt.getCreatedAt().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Место приемки товара
            Row placeRow = sheet.createRow(rowNum++);
            createCell(placeRow, 0, "Место приемки товара", leftAlignedStyle);
            String warehouseName = fixEncodingIssue(receipt.getStock().getName());
            createCell(placeRow, 1, warehouseName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 8));
            
            rowNum++; // Пустая строка
            
            // Настоящий акт составлен комиссией
            Row commissionRow = sheet.createRow(rowNum++);
            createCell(commissionRow, 0, "Настоящий акт составлен комиссией, которая установила:", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            Row commissionRow2 = sheet.createRow(rowNum++);
            createCell(commissionRow2, 0, "что согласно транспортным документам", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            rowNum++; // Пустая строка
            
            // Заголовок таблицы товаров (страница 2)
            Row tableHeaderRow1 = sheet.createRow(rowNum++);
            tableHeaderRow1.setHeightInPoints(40);
            createCell(tableHeaderRow1, 0, "Товар", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 0, 0));
            
            createCell(tableHeaderRow1, 1, "Единица измерения", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 4));
            
            createCell(tableHeaderRow1, 5, "Цена, руб. коп.", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 5, 5));
            
            createCell(tableHeaderRow1, 6, "По документам поставщика значилось", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 6, 10));
            
            Row tableHeaderRow2 = sheet.createRow(rowNum++);
            tableHeaderRow2.setHeightInPoints(30);
            createCell(tableHeaderRow2, 1, "наименование", boldBorderedStyle);
            createCell(tableHeaderRow2, 2, "код", boldBorderedStyle);
            createCell(tableHeaderRow2, 3, "Катего-рия, сорт", boldBorderedStyle);
            createCell(tableHeaderRow2, 4, "наимено-вание код по ОКЕИ", boldBorderedStyle);
            
            createCell(tableHeaderRow2, 6, "количество", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 6, 7));
            
            createCell(tableHeaderRow2, 8, "масса", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 8, 9));
            
            createCell(tableHeaderRow2, 10, "стоимость, руб. коп.", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 10, 10));
            
            Row tableHeaderRow3 = sheet.createRow(rowNum++);
            tableHeaderRow3.setHeightInPoints(25);
            for (int i = 0; i <= 10; i++) {
                createCell(tableHeaderRow3, i, String.valueOf(i + 1), boldBorderedStyle);
            }
            
            // Данные товаров
            int itemNum = 1;
            double totalSum = 0;
            for (var item : receipt.getReceiptItems()) {
                Row itemRow = sheet.createRow(rowNum++);
                itemRow.setHeightInPoints(20);
                
                createCell(itemRow, 0, String.valueOf(itemNum++), borderedStyle);
                
                String itemName = fixEncodingIssue(item.getItem().getName());
                createCell(itemRow, 1, itemName, borderedStyle);
                createCell(itemRow, 2, "", borderedStyle);
                createCell(itemRow, 3, "", borderedStyle);
                createCell(itemRow, 4, "шт.", borderedStyle);
                createCell(itemRow, 5, String.format("%.2f", (double) item.getItem().getPrice()), borderedStyle);
                createCell(itemRow, 6, String.valueOf(item.getQuantity()), borderedStyle);
                createCell(itemRow, 7, "", borderedStyle);
                createCell(itemRow, 8, "", borderedStyle);
                createCell(itemRow, 9, "", borderedStyle);
                
                double sum = item.getQuantity() * (double) item.getItem().getPrice();
                createCell(itemRow, 10, String.format("%.2f", sum), borderedStyle);
                totalSum += sum;
            }
            
            // Итого
            Row totalRow = sheet.createRow(rowNum++);
            totalRow.setHeightInPoints(20);
            createCell(totalRow, 0, "", borderedStyle);
            createCell(totalRow, 1, "", borderedStyle);
            createCell(totalRow, 2, "", borderedStyle);
            createCell(totalRow, 3, "", borderedStyle);
            createCell(totalRow, 4, "", borderedStyle);
            createCell(totalRow, 5, "", borderedStyle);
            createCell(totalRow, 6, "", borderedStyle);
            createCell(totalRow, 7, "", borderedStyle);
            createCell(totalRow, 8, "", borderedStyle);
            createCell(totalRow, 9, "Итого", boldBorderedStyle);
            createCell(totalRow, 10, String.format("%.2f", totalSum), boldBorderedStyle);
            
            rowNum += 2; // Пустые строки
            
            // Подписи
            Row signRow1 = sheet.createRow(rowNum++);
            createCell(signRow1, 0, "Грузоотправитель:", leftAlignedStyle);
            String supplierName = fixEncodingIssue(receipt.getSupplier());
            createCell(signRow1, 1, supplierName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 8));
            
            rowNum++;
            
            Row signRow2 = sheet.createRow(rowNum++);
            createCell(signRow2, 0, "Грузополучатель:", leftAlignedStyle);
            createCell(signRow2, 1, orgName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 8));
            
            // Ширина колонок
            sheet.setColumnWidth(0, 2000);
            sheet.setColumnWidth(1, 6000);
            sheet.setColumnWidth(2, 2500);
            sheet.setColumnWidth(3, 2500);
            sheet.setColumnWidth(4, 3000);
            sheet.setColumnWidth(5, 3000);
            sheet.setColumnWidth(6, 3000);
            sheet.setColumnWidth(7, 3000);
            sheet.setColumnWidth(8, 3000);
            sheet.setColumnWidth(9, 3000);
            sheet.setColumnWidth(10, 3500);
            
            // Сохранение файла
            String fileName = "TORG-1_" + receipt.getId() + "_" + System.currentTimeMillis() + ".xlsx";
            String filePath = DOCUMENTS_PATH + fileName;
            
            File directory = new File(DOCUMENTS_PATH);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            FileOutputStream outputStream = new FileOutputStream(filePath);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            
            return filePath;
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    
    // ==================== ГЕНЕРАЦИЯ ТОРГ-13 ====================
    
    @Override
    public String generateTorg13(Transfer transfer) {
        try {
            Optional<OrganizationSettings> optionalSettings = organizationSettingsService.getSettings();
            OrganizationSettings settings = optionalSettings.orElse(new OrganizationSettings());
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("ТОРГ-13");
            
            // Стили
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle borderedStyle = createBorderedStyle(workbook);
            CellStyle boldBorderedStyle = createBoldBorderedStyle(workbook);
            CellStyle leftAlignedStyle = createLeftAlignedStyle(workbook);
            CellStyle rightAlignedStyle = createRightAlignedStyle(workbook);
            
            int rowNum = 0;
            
            // Правый верхний угол
            Row row0 = sheet.createRow(rowNum++);
            row0.setHeightInPoints(30);
            createCell(row0, 8, "Унифицированная форма № ТОРГ-13", rightAlignedStyle);
            createCell(row0, 9, "Утверждена постановлением Госкомстата", rightAlignedStyle);
            
            Row row1 = sheet.createRow(rowNum++);
            createCell(row1, 9, "России от 25.12.98 г. № 132", rightAlignedStyle);
            
            rowNum++; // Пустая строка
            
            // Код форм
            Row row3 = sheet.createRow(rowNum++);
            createCell(row3, 8, "Код", boldBorderedStyle);
            
            Row row4 = sheet.createRow(rowNum++);
            createCell(row4, 7, "Форма по ОКУД", leftAlignedStyle);
            createCell(row4, 8, "0330213", borderedStyle);
            
            Row row5 = sheet.createRow(rowNum++);
            createCell(row5, 7, "по ОКПО", leftAlignedStyle);
            createCell(row5, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Организация
            Row orgRow = sheet.createRow(rowNum++);
            createCell(orgRow, 0, "Организация", leftAlignedStyle);
            String orgName = fixEncodingIssue(settings.getOrganizationName());
            createCell(orgRow, 1, orgName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            createCell(orgRow, 7, "Вид деятельности по ОКДП", leftAlignedStyle);
            createCell(orgRow, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Заголовок
            Row titleRow = sheet.createRow(rowNum++);
            titleRow.setHeightInPoints(25);
            createCell(titleRow, 0, "НАКЛАДНАЯ", headerStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            Row subtitleRow = sheet.createRow(rowNum++);
            subtitleRow.setHeightInPoints(25);
            createCell(subtitleRow, 0, "НА ВНУТРЕННЕЕ ПЕРЕМЕЩЕНИЕ, ПЕРЕДАЧУ ТОВАРОВ, ТАРЫ", headerStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            rowNum++; // Пустая строка
            
            // Номер и дата
            Row numDateRow = sheet.createRow(rowNum++);
            createCell(numDateRow, 3, "Номер документа", leftAlignedStyle);
            createCell(numDateRow, 4, transfer.getId().toString(), borderedStyle);
            createCell(numDateRow, 5, "Дата составления", leftAlignedStyle);
            createCell(numDateRow, 6, transfer.getCreatedAt().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Отправитель / Получатель
            Row senderReceiverHeaderRow = sheet.createRow(rowNum++);
            createCell(senderReceiverHeaderRow, 0, "Отправитель", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 0, 2));
            createCell(senderReceiverHeaderRow, 3, "Получатель", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 3, 5));
            createCell(senderReceiverHeaderRow, 6, "Корреспондирующий счет", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 6, 8));
            
            Row senderReceiverRow1 = sheet.createRow(rowNum++);
            createCell(senderReceiverRow1, 0, "структурное подразделение", borderedStyle);
            createCell(senderReceiverRow1, 1, "вид деятельности", borderedStyle);
            createCell(senderReceiverRow1, 2, "", borderedStyle);
            createCell(senderReceiverRow1, 3, "структурное подразделение", borderedStyle);
            createCell(senderReceiverRow1, 4, "вид деятельности", borderedStyle);
            createCell(senderReceiverRow1, 5, "", borderedStyle);
            createCell(senderReceiverRow1, 6, "счет, субсчет", borderedStyle);
            createCell(senderReceiverRow1, 7, "", borderedStyle);
            createCell(senderReceiverRow1, 8, "код аналитического учета", borderedStyle);
            
            Row senderReceiverRow2 = sheet.createRow(rowNum++);
            String fromStockName = fixEncodingIssue(transfer.getFromStock().getName());
            String toStockName = fixEncodingIssue(transfer.getToStock().getName());
            createCell(senderReceiverRow2, 0, fromStockName, borderedStyle);
            createCell(senderReceiverRow2, 1, "", borderedStyle);
            createCell(senderReceiverRow2, 2, "", borderedStyle);
            createCell(senderReceiverRow2, 3, toStockName, borderedStyle);
            createCell(senderReceiverRow2, 4, "", borderedStyle);
            createCell(senderReceiverRow2, 5, "", borderedStyle);
            createCell(senderReceiverRow2, 6, "", borderedStyle);
            createCell(senderReceiverRow2, 7, "", borderedStyle);
            createCell(senderReceiverRow2, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Таблица товаров
            Row tableHeaderRow1 = sheet.createRow(rowNum++);
            tableHeaderRow1.setHeightInPoints(40);
            createCell(tableHeaderRow1, 0, "Товар, тара", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 0, 2));
            
            createCell(tableHeaderRow1, 3, "Единица измерения", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 3, 4));
            
            createCell(tableHeaderRow1, 5, "Отпущено", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 5, 7));
            
            createCell(tableHeaderRow1, 8, "По учетным ценам", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 8, 9));
            
            Row tableHeaderRow2 = sheet.createRow(rowNum++);
            tableHeaderRow2.setHeightInPoints(30);
            createCell(tableHeaderRow2, 3, "наименование", boldBorderedStyle);
            createCell(tableHeaderRow2, 4, "код", boldBorderedStyle);
            createCell(tableHeaderRow2, 5, "количество", boldBorderedStyle);
            createCell(tableHeaderRow2, 6, "масса (нетто)", boldBorderedStyle);
            createCell(tableHeaderRow2, 7, "цена, руб. коп.", boldBorderedStyle);
            
            Row tableHeaderRow3 = sheet.createRow(rowNum++);
            tableHeaderRow3.setHeightInPoints(25);
            createCell(tableHeaderRow3, 0, "наименование, характеристика", boldBorderedStyle);
            createCell(tableHeaderRow3, 1, "код", boldBorderedStyle);
            createCell(tableHeaderRow3, 2, "Сорт", boldBorderedStyle);
            for (int i = 3; i <= 9; i++) {
                createCell(tableHeaderRow3, i, String.valueOf(i + 1), boldBorderedStyle);
            }
            
            // Данные товаров
            int itemNum = 1;
            double totalSum = 0;
            for (var item : transfer.getTransferItems()) {
                Row itemRow = sheet.createRow(rowNum++);
                itemRow.setHeightInPoints(20);
                
                String itemName = fixEncodingIssue(item.getItem().getName());
                createCell(itemRow, 0, itemName, borderedStyle);
                createCell(itemRow, 1, "", borderedStyle);
                createCell(itemRow, 2, "", borderedStyle);
                createCell(itemRow, 3, "шт.", borderedStyle);
                createCell(itemRow, 4, "", borderedStyle);
                createCell(itemRow, 5, String.valueOf(item.getQuantity()), borderedStyle);
                createCell(itemRow, 6, "", borderedStyle);
                createCell(itemRow, 7, String.format("%.2f", (double) item.getItem().getPrice()), borderedStyle);
                
                double sum = item.getQuantity() * (double) item.getItem().getPrice();
                createCell(itemRow, 8, String.format("%.2f", sum), borderedStyle);
                createCell(itemRow, 9, "", borderedStyle);
                totalSum += sum;
            }
            
            // Итого
            Row totalRow = sheet.createRow(rowNum++);
            totalRow.setHeightInPoints(20);
            for (int i = 0; i < 7; i++) {
                createCell(totalRow, i, "", borderedStyle);
            }
            createCell(totalRow, 7, "Итого", boldBorderedStyle);
            createCell(totalRow, 8, String.format("%.2f", totalSum), boldBorderedStyle);
            createCell(totalRow, 9, "X", boldBorderedStyle);
            
            Row totalRow2 = sheet.createRow(rowNum++);
            totalRow2.setHeightInPoints(20);
            for (int i = 0; i < 7; i++) {
                createCell(totalRow2, i, "", borderedStyle);
            }
            createCell(totalRow2, 7, "Всего по накладной", boldBorderedStyle);
            createCell(totalRow2, 8, "", borderedStyle);
            createCell(totalRow2, 9, "X", boldBorderedStyle);
            
            rowNum += 2; // Пустые строки
            
            // Подписи
            Row signRow1 = sheet.createRow(rowNum++);
            createCell(signRow1, 0, "Отпустил", leftAlignedStyle);
            createCell(signRow1, 1, "___________________", leftAlignedStyle);
            createCell(signRow1, 2, "___________________", leftAlignedStyle);
            createCell(signRow1, 3, "Товар и тару по количеству и надлежащему качеству", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 3, 8));
            
            Row signRow2 = sheet.createRow(rowNum++);
            createCell(signRow2, 1, "(должность)", leftAlignedStyle);
            createCell(signRow2, 2, "(подпись)", leftAlignedStyle);
            createCell(signRow2, 3, "(расшифровка подписи)", leftAlignedStyle);
            
            rowNum++;
            
            Row signRow3 = sheet.createRow(rowNum++);
            createCell(signRow3, 0, "Получил", leftAlignedStyle);
            createCell(signRow3, 1, "___________________", leftAlignedStyle);
            createCell(signRow3, 2, "___________________", leftAlignedStyle);
            createCell(signRow3, 3, "___________________", leftAlignedStyle);
            
            // Ширина колонок
            sheet.setColumnWidth(0, 6000);
            sheet.setColumnWidth(1, 3000);
            sheet.setColumnWidth(2, 2500);
            sheet.setColumnWidth(3, 3000);
            sheet.setColumnWidth(4, 2500);
            sheet.setColumnWidth(5, 3000);
            sheet.setColumnWidth(6, 3000);
            sheet.setColumnWidth(7, 3500);
            sheet.setColumnWidth(8, 3500);
            sheet.setColumnWidth(9, 3000);
            
            // Сохранение файла
            String fileName = "TORG-13_" + transfer.getId() + "_" + System.currentTimeMillis() + ".xlsx";
            String filePath = DOCUMENTS_PATH + fileName;
            
            File directory = new File(DOCUMENTS_PATH);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            FileOutputStream outputStream = new FileOutputStream(filePath);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            
            return filePath;
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    
    // ==================== ГЕНЕРАЦИЯ ТОРГ-16 ====================
    
    @Override
    public String generateTorg16(WriteOff writeOff) {
        try {
            Optional<OrganizationSettings> optionalSettings = organizationSettingsService.getSettings();
            OrganizationSettings settings = optionalSettings.orElse(new OrganizationSettings());
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("ТОРГ-16");
            
            // Стили
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle borderedStyle = createBorderedStyle(workbook);
            CellStyle boldBorderedStyle = createBoldBorderedStyle(workbook);
            CellStyle leftAlignedStyle = createLeftAlignedStyle(workbook);
            CellStyle rightAlignedStyle = createRightAlignedStyle(workbook);
            
            int rowNum = 0;
            
            // Правый верхний угол
            Row row0 = sheet.createRow(rowNum++);
            row0.setHeightInPoints(30);
            createCell(row0, 8, "Унифицированная форма № ТОРГ-16", rightAlignedStyle);
            createCell(row0, 9, "Утверждена постановлением Госкомстата", rightAlignedStyle);
            
            Row row1 = sheet.createRow(rowNum++);
            createCell(row1, 9, "России от 25.12.98 г. № 132", rightAlignedStyle);
            
            rowNum++; // Пустая строка
            
            // Код форм
            Row row3 = sheet.createRow(rowNum++);
            createCell(row3, 8, "Код", boldBorderedStyle);
            
            Row row4 = sheet.createRow(rowNum++);
            createCell(row4, 7, "Форма по ОКУД", leftAlignedStyle);
            createCell(row4, 8, "0330216", borderedStyle);
            
            Row row5 = sheet.createRow(rowNum++);
            createCell(row5, 7, "по ОКПО", leftAlignedStyle);
            createCell(row5, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Организация
            Row orgRow = sheet.createRow(rowNum++);
            createCell(orgRow, 0, "Организация", leftAlignedStyle);
            String orgName = fixEncodingIssue(settings.getOrganizationName());
            createCell(orgRow, 1, orgName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            createCell(orgRow, 7, "Вид деятельности по ОКДП", leftAlignedStyle);
            createCell(orgRow, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Структурное подразделение
            Row structRow = sheet.createRow(rowNum++);
            createCell(structRow, 0, "Структурное подразделение", leftAlignedStyle);
            createCell(structRow, 1, "", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            
            rowNum++; // Пустая строка
            
            // Основание для составления акта
            Row baseRow = sheet.createRow(rowNum++);
            createCell(baseRow, 0, "Основание для составления акта", leftAlignedStyle);
            createCell(baseRow, 1, "приказ, распоряжение", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            createCell(baseRow, 7, "номер", leftAlignedStyle);
            createCell(baseRow, 8, "", borderedStyle);
            
            Row baseRow2 = sheet.createRow(rowNum++);
            createCell(baseRow2, 1, "(наименование, номер, дата)", leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 6));
            createCell(baseRow2, 7, "дата", leftAlignedStyle);
            createCell(baseRow2, 8, "", borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Заголовок АКТ
            Row actTitleRow = sheet.createRow(rowNum++);
            actTitleRow.setHeightInPoints(20);
            createCell(actTitleRow, 0, "АКТ", headerStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            Row actSubtitleRow = sheet.createRow(rowNum++);
            actSubtitleRow.setHeightInPoints(20);
            createCell(actSubtitleRow, 0, "О СПИСАНИИ ТОВАРОВ", headerStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 8));
            
            rowNum++; // Пустая строка
            
            // Номер и дата
            Row numDateRow = sheet.createRow(rowNum++);
            createCell(numDateRow, 3, "Номер документа", leftAlignedStyle);
            createCell(numDateRow, 4, writeOff.getId().toString(), borderedStyle);
            createCell(numDateRow, 5, "Дата составления", leftAlignedStyle);
            createCell(numDateRow, 6, writeOff.getCreatedAt().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), borderedStyle);
            
            rowNum++; // Пустая строка
            
            // Склад
            Row stockRow = sheet.createRow(rowNum++);
            createCell(stockRow, 0, "Склад:", leftAlignedStyle);
            String stockName = fixEncodingIssue(writeOff.getStock().getName());
            createCell(stockRow, 1, stockName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 8));
            
            rowNum += 2; // Пустые строки
            
            // Таблица товаров
            Row tableHeaderRow1 = sheet.createRow(rowNum++);
            tableHeaderRow1.setHeightInPoints(40);
            createCell(tableHeaderRow1, 0, "Товар", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 0, 1));
            
            createCell(tableHeaderRow1, 2, "Единица измерения", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 2, 3));
            
            createCell(tableHeaderRow1, 4, "Количество", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 4, 4));
            
            createCell(tableHeaderRow1, 5, "Масса", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 5, 5));
            
            createCell(tableHeaderRow1, 6, "Цена, руб. коп.", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 6, 6));
            
            createCell(tableHeaderRow1, 7, "Стоимость, руб. коп.", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 7, 7));
            
            createCell(tableHeaderRow1, 8, "Примечание", boldBorderedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum, 8, 8));
            
            Row tableHeaderRow2 = sheet.createRow(rowNum++);
            tableHeaderRow2.setHeightInPoints(30);
            createCell(tableHeaderRow2, 2, "наименование", boldBorderedStyle);
            createCell(tableHeaderRow2, 3, "код по ОКЕИ", boldBorderedStyle);
            
            Row tableHeaderRow3 = sheet.createRow(rowNum++);
            tableHeaderRow3.setHeightInPoints(25);
            createCell(tableHeaderRow3, 0, "наименование", boldBorderedStyle);
            createCell(tableHeaderRow3, 1, "код", boldBorderedStyle);
            for (int i = 2; i <= 8; i++) {
                createCell(tableHeaderRow3, i, String.valueOf(i + 1), boldBorderedStyle);
            }
            
            // Данные товаров
            int itemNum = 1;
            double totalSum = 0;
            for (var item : writeOff.getWriteOffItems()) {
                Row itemRow = sheet.createRow(rowNum++);
                itemRow.setHeightInPoints(20);
                
                String itemName = fixEncodingIssue(item.getItem().getName());
                createCell(itemRow, 0, itemName, borderedStyle);
                createCell(itemRow, 1, String.valueOf(item.getItem().getId()), borderedStyle);
                createCell(itemRow, 2, "шт.", borderedStyle);
                createCell(itemRow, 3, "", borderedStyle);
                createCell(itemRow, 4, String.valueOf(item.getQuantity()), borderedStyle);
                createCell(itemRow, 5, "", borderedStyle);
                createCell(itemRow, 6, String.format("%.2f", (double) item.getItem().getPrice()), borderedStyle);
                
                double sum = item.getQuantity() * (double) item.getItem().getPrice();
                createCell(itemRow, 7, String.format("%.2f", sum), borderedStyle);
                createCell(itemRow, 8, "", borderedStyle);
                totalSum += sum;
            }
            
            // Итого
            Row totalRow = sheet.createRow(rowNum++);
            totalRow.setHeightInPoints(20);
            for (int i = 0; i < 6; i++) {
                createCell(totalRow, i, "", borderedStyle);
            }
            createCell(totalRow, 6, "Итого", boldBorderedStyle);
            createCell(totalRow, 7, String.format("%.2f", totalSum), boldBorderedStyle);
            createCell(totalRow, 8, "", borderedStyle);
            
            rowNum += 2; // Пустые строки
            
            // Сумма списания
            Row sumRow = sheet.createRow(rowNum++);
            createCell(sumRow, 0, "Сумма списания", leftAlignedStyle);
            createCell(sumRow, 1, String.format("%.2f руб.", totalSum), leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 8));
            
            rowNum += 2; // Пустые строки
            
            // Подписи
            Row signRow1 = sheet.createRow(rowNum++);
            createCell(signRow1, 0, "Председатель комиссии:", leftAlignedStyle);
            createCell(signRow1, 1, "___________________", leftAlignedStyle);
            createCell(signRow1, 2, "___________________", leftAlignedStyle);
            createCell(signRow1, 3, "___________________", leftAlignedStyle);
            
            Row signRow2 = sheet.createRow(rowNum++);
            createCell(signRow2, 1, "(должность)", leftAlignedStyle);
            createCell(signRow2, 2, "(подпись)", leftAlignedStyle);
            createCell(signRow2, 3, "(расшифровка подписи)", leftAlignedStyle);
            
            rowNum++;
            
            Row signRow3 = sheet.createRow(rowNum++);
            createCell(signRow3, 0, "Члены комиссии:", leftAlignedStyle);
            createCell(signRow3, 1, "___________________", leftAlignedStyle);
            createCell(signRow3, 2, "___________________", leftAlignedStyle);
            createCell(signRow3, 3, "___________________", leftAlignedStyle);
            
            // Ширина колонок
            sheet.setColumnWidth(0, 6000);
            sheet.setColumnWidth(1, 3000);
            sheet.setColumnWidth(2, 3000);
            sheet.setColumnWidth(3, 2500);
            sheet.setColumnWidth(4, 3000);
            sheet.setColumnWidth(5, 3000);
            sheet.setColumnWidth(6, 3500);
            sheet.setColumnWidth(7, 3500);
            sheet.setColumnWidth(8, 3000);
            
            // Сохранение файла
            String fileName = "TORG-16_" + writeOff.getId() + "_" + System.currentTimeMillis() + ".xlsx";
            String filePath = DOCUMENTS_PATH + fileName;
            
            File directory = new File(DOCUMENTS_PATH);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            FileOutputStream outputStream = new FileOutputStream(filePath);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            
            return filePath;
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }
    
    // ==================== ГЕНЕРАЦИЯ НАКЛАДНОЙ ====================
    
    @Override
    public String generateNakladnaya(Receipt receipt) {
        try {
            Optional<OrganizationSettings> optionalSettings = organizationSettingsService.getSettings();
            OrganizationSettings settings = optionalSettings.orElse(new OrganizationSettings());
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Накладная");
            
            // Стили
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle borderedStyle = createBorderedStyle(workbook);
            CellStyle boldBorderedStyle = createBoldBorderedStyle(workbook);
            CellStyle leftAlignedStyle = createLeftAlignedStyle(workbook);
            
            int rowNum = 0;
            
            // Заголовок
            Row titleRow = sheet.createRow(rowNum++);
            titleRow.setHeightInPoints(25);
            createCell(titleRow, 0, "НАКЛАДНАЯ", headerStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 5));
            
            rowNum++; // Пустая строка
            
            // Организация
            Row orgRow = sheet.createRow(rowNum++);
            createCell(orgRow, 0, "Организация:", leftAlignedStyle);
            String orgName = fixEncodingIssue(settings.getOrganizationName());
            createCell(orgRow, 1, orgName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 5));
            
            // Поставщик
            Row supplierRow = sheet.createRow(rowNum++);
            createCell(supplierRow, 0, "Поставщик:", leftAlignedStyle);
            String supplierName = fixEncodingIssue(receipt.getSupplier());
            createCell(supplierRow, 1, supplierName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 5));
            
            // Склад
            Row stockRow = sheet.createRow(rowNum++);
            createCell(stockRow, 0, "Склад:", leftAlignedStyle);
            String stockName = fixEncodingIssue(receipt.getStock().getName());
            createCell(stockRow, 1, stockName, leftAlignedStyle);
            sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 1, 5));
            
            rowNum++; // Пустая строка
            
            // Номер и дата
            Row numRow = sheet.createRow(rowNum++);
            createCell(numRow, 0, "№", leftAlignedStyle);
            createCell(numRow, 1, receipt.getId().toString(), leftAlignedStyle);
            createCell(numRow, 2, "от", leftAlignedStyle);
            createCell(numRow, 3, receipt.getCreatedAt().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), leftAlignedStyle);
            
            rowNum++; // Пустая строка
            
            // Таблица товаров
            Row tableHeaderRow = sheet.createRow(rowNum++);
            tableHeaderRow.setHeightInPoints(30);
            createCell(tableHeaderRow, 0, "№ п/п", boldBorderedStyle);
            createCell(tableHeaderRow, 1, "Наименование товарно-материальных ценностей", boldBorderedStyle);
            createCell(tableHeaderRow, 2, "Ед. изм.", boldBorderedStyle);
            createCell(tableHeaderRow, 3, "Количество", boldBorderedStyle);
            createCell(tableHeaderRow, 4, "Цена, руб. коп.", boldBorderedStyle);
            createCell(tableHeaderRow, 5, "Сумма, руб. коп.", boldBorderedStyle);
            
            // Данные товаров
            int itemNum = 1;
            double totalSum = 0;
            for (var item : receipt.getReceiptItems()) {
                Row itemRow = sheet.createRow(rowNum++);
                itemRow.setHeightInPoints(20);
                
                createCell(itemRow, 0, String.valueOf(itemNum++), borderedStyle);
                
                String itemName = fixEncodingIssue(item.getItem().getName());
                createCell(itemRow, 1, itemName, borderedStyle);
                createCell(itemRow, 2, "шт.", borderedStyle);
                createCell(itemRow, 3, String.valueOf(item.getQuantity()), borderedStyle);
                createCell(itemRow, 4, String.format("%.2f", (double) item.getItem().getPrice()), borderedStyle);
                
                double sum = item.getQuantity() * (double) item.getItem().getPrice();
                createCell(itemRow, 5, String.format("%.2f", sum), borderedStyle);
                totalSum += sum;
            }
            
            // Итого
            Row totalRow = sheet.createRow(rowNum++);
            totalRow.setHeightInPoints(20);
            for (int i = 0; i < 4; i++) {
                createCell(totalRow, i, "", borderedStyle);
            }
            createCell(totalRow, 4, "Итого:", boldBorderedStyle);
            createCell(totalRow, 5, String.format("%.2f", totalSum), boldBorderedStyle);
            
            rowNum += 2; // Пустые строки
            
            // Подписи
            Row signRow1 = sheet.createRow(rowNum++);
            createCell(signRow1, 0, "Отпуск разрешил", leftAlignedStyle);
            createCell(signRow1, 1, "___________________", leftAlignedStyle);
            createCell(signRow1, 2, "___________________", leftAlignedStyle);
            createCell(signRow1, 3, "___________________", leftAlignedStyle);
            
            Row signRow2 = sheet.createRow(rowNum++);
            createCell(signRow2, 1, "(должность)", leftAlignedStyle);
            createCell(signRow2, 2, "(подпись)", leftAlignedStyle);
            createCell(signRow2, 3, "(расшифровка подписи)", leftAlignedStyle);
            
            rowNum++;
            
            Row signRow3 = sheet.createRow(rowNum++);
            createCell(signRow3, 0, "Отпустил", leftAlignedStyle);
            createCell(signRow3, 1, "___________________", leftAlignedStyle);
            createCell(signRow3, 2, "___________________", leftAlignedStyle);
            createCell(signRow3, 3, "___________________", leftAlignedStyle);
            
            rowNum++;
            
            Row signRow4 = sheet.createRow(rowNum++);
            createCell(signRow4, 0, "Получил", leftAlignedStyle);
            createCell(signRow4, 1, "___________________", leftAlignedStyle);
            createCell(signRow4, 2, "___________________", leftAlignedStyle);
            createCell(signRow4, 3, "___________________", leftAlignedStyle);
            
            // Ширина колонок
            sheet.setColumnWidth(0, 2000);
            sheet.setColumnWidth(1, 8000);
            sheet.setColumnWidth(2, 3000);
            sheet.setColumnWidth(3, 3000);
            sheet.setColumnWidth(4, 4000);
            sheet.setColumnWidth(5, 4000);
            
            // Сохранение файла
            String fileName = "Nakladnaya_" + receipt.getId() + "_" + System.currentTimeMillis() + ".xlsx";
            String filePath = DOCUMENTS_PATH + fileName;
            
            File directory = new File(DOCUMENTS_PATH);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            FileOutputStream outputStream = new FileOutputStream(filePath);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            
            return filePath;
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }
}
