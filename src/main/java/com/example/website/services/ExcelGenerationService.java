package com.example.website.services;

import com.example.website.models.Receipt;
import com.example.website.models.Transfer;
import com.example.website.models.WriteOff;

public interface ExcelGenerationService {
    String generateTorg16(WriteOff writeOff);
    String generateTorg13(Transfer transfer);
    String generateTorg1(Receipt receipt);
    String generateNakladnaya(Receipt receipt);
}
