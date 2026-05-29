package com.example.website.controllers;

import com.example.website.models.Document;
import com.example.website.models.Receipt;
import com.example.website.models.Transfer;
import com.example.website.models.WriteOff;
import com.example.website.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
public class DocumentController {
    
    @Autowired
    private ReceiptsService receiptsService;
    
    @Autowired
    private TransfersService transfersService;
    
    @Autowired
    private WriteOffService writeOffService;
    
    @Autowired
    private ExcelGenerationService excelGenerationService;
    
    @Autowired
    private DocumentsService documentsService;
    
    @GetMapping("/documents")
    public String getAllDocuments(Model model) {
        List<Document> documents = documentsService.findAll();
        model.addAttribute("documents", documents);
        return "docs";
    }
    
    @GetMapping("/documents/{id}")
    public String getDocument(@PathVariable("id") Long id, Model model) {
        Optional<Document> optionalDocument = documentsService.getById(id);
        if (optionalDocument.isPresent()) {
            Document document = optionalDocument.get();
            model.addAttribute("document", document);
            return "doc";
        } else {
            return "error";
        }
    }
    
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long id) {
        try {
            Optional<Document> optionalDocument = documentsService.getById(id);
            if (optionalDocument.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            
            Document document = optionalDocument.get();
            File file = new File(document.getPath());
            
            if (file.exists()) {
                Resource resource = new FileSystemResource(file);
                
                // Извлекаем только имя файла для заголовка
                String actualFileName = file.getName();
                
                HttpHeaders headers = new HttpHeaders();
                headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + actualFileName);
                headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
                
                return ResponseEntity.ok()
                        .headers(headers)
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/generateTorg16/{id}")
    public ResponseEntity<Resource> generateTorg16(@PathVariable("id") Long id) {
        Optional<WriteOff> optionalWriteOff = writeOffService.getById(id);
        if (optionalWriteOff.isPresent()) {
            WriteOff writeOff = optionalWriteOff.get();
            String filePath = excelGenerationService.generateTorg16(writeOff);
            
            Document document = new Document();
            document.setName("ТОРГ-16");
            document.setCreatedAt(LocalDateTime.now());
            document.setOperationId(writeOff.getId());
            document.setPath(filePath);
            documentsService.save(document);
            
            try {
                File file = new File(filePath);
                if (file.exists()) {
                    Resource resource = new FileSystemResource(file);
                    
                    HttpHeaders headers = new HttpHeaders();
                    headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=TORG-16_WriteOff_" + id + ".xlsx");
                    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
                    
                    return ResponseEntity.ok()
                            .headers(headers)
                            .body(resource);
                } else {
                    return ResponseEntity.notFound().build();
                }
            } catch (Exception e) {
                return ResponseEntity.notFound().build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/generateTorg13/{id}")
    public ResponseEntity<Resource> generateTorg13(@PathVariable("id") Long id) {
        Optional<Transfer> optionalTransfer = transfersService.getById(id);
        if (optionalTransfer.isPresent()) {
            Transfer transfer = optionalTransfer.get();
            String filePath = excelGenerationService.generateTorg13(transfer);
            
            Document document = new Document();
            document.setName("ТОРГ-13");
            document.setCreatedAt(LocalDateTime.now());
            document.setOperationId(transfer.getId());
            document.setPath(filePath);
            documentsService.save(document);
            
            try {
                File file = new File(filePath);
                if (file.exists()) {
                    Resource resource = new FileSystemResource(file);
                    
                    HttpHeaders headers = new HttpHeaders();
                    headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=TORG-13_Transfer_" + id + ".xlsx");
                    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
                    
                    return ResponseEntity.ok()
                            .headers(headers)
                            .body(resource);
                } else {
                    return ResponseEntity.notFound().build();
                }
            } catch (Exception e) {
                return ResponseEntity.notFound().build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/generateNakladnaya/{id}")
    public ResponseEntity<Resource> generateNakladnaya(@PathVariable("id") Long id) {
        Optional<Receipt> optionalReceipt = receiptsService.getById(id);
        if (optionalReceipt.isPresent()) {
            Receipt receipt = optionalReceipt.get();
            String filePath = excelGenerationService.generateNakladnaya(receipt);
            
            Document document = new Document();
            document.setName("Накладная");
            document.setCreatedAt(LocalDateTime.now());
            document.setOperationId(receipt.getId());
            document.setPath(filePath);
            documentsService.save(document);
            
            try {
                File file = new File(filePath);
                if (file.exists()) {
                    Resource resource = new FileSystemResource(file);
                    
                    HttpHeaders headers = new HttpHeaders();
                    headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Nakladnaya_Receipt_" + id + ".xlsx");
                    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
                    
                    return ResponseEntity.ok()
                            .headers(headers)
                            .body(resource);
                } else {
                    return ResponseEntity.notFound().build();
                }
            } catch (Exception e) {
                return ResponseEntity.notFound().build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/generateTorg1/{id}")
    public ResponseEntity<Resource> generateTorg1(@PathVariable("id") Long id) {
        Optional<Receipt> optionalReceipt = receiptsService.getById(id);
        if (optionalReceipt.isPresent()) {
            Receipt receipt = optionalReceipt.get();
            String filePath = excelGenerationService.generateTorg1(receipt);
            
            Document document = new Document();
            document.setName("ТОРГ-1");
            document.setCreatedAt(LocalDateTime.now());
            document.setOperationId(receipt.getId());
            document.setPath(filePath);
            documentsService.save(document);
            
            try {
                File file = new File(filePath);
                if (file.exists()) {
                    Resource resource = new FileSystemResource(file);
                    
                    HttpHeaders headers = new HttpHeaders();
                    headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=TORG-1_Receipt_" + id + ".xlsx");
                    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
                    
                    return ResponseEntity.ok()
                            .headers(headers)
                            .body(resource);
                } else {
                    return ResponseEntity.notFound().build();
                }
            } catch (Exception e) {
                return ResponseEntity.notFound().build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
