package com.example.website.models;

import javax.persistence.*;

@Entity
@Table(name = "company_settings")
public class CompanySettings {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "company_name", nullable = false)
    private String companyName;
    
    @Column(name = "company_type")
    private String companyType; // ИП, ООО, АО и т.д.
    
    @Column(name = "inn")
    private String inn;
    
    @Column(name = "ogrn")
    private String ogrn;
    
    @Column(name = "kpp")
    private String kpp;
    
    @Column(name = "legal_address")
    private String legalAddress;
    
    @Column(name = "actual_address")
    private String actualAddress;
    
    @Column(name = "phone")
    private String phone;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "director_name")
    private String directorName;
    
    @Column(name = "director_position")
    private String directorPosition;
    
    @Column(name = "accountant_name")
    private String accountantName;
    
    @Column(name = "bank_name")
    private String bankName;
    
    @Column(name = "bank_account")
    private String bankAccount;
    
    @Column(name = "correspondent_account")
    private String correspondentAccount;
    
    @Column(name = "bik")
    private String bik;
    
    // Конструкторы
    public CompanySettings() {
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }
    
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    
    public String getCompanyType() {
        return companyType;
    }
    
    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }
    
    public String getInn() {
        return inn;
    }
    
    public void setInn(String inn) {
        this.inn = inn;
    }
    
    public String getOgrn() {
        return ogrn;
    }
    
    public void setOgrn(String ogrn) {
        this.ogrn = ogrn;
    }
    
    public String getKpp() {
        return kpp;
    }
    
    public void setKpp(String kpp) {
        this.kpp = kpp;
    }
    
    public String getLegalAddress() {
        return legalAddress;
    }
    
    public void setLegalAddress(String legalAddress) {
        this.legalAddress = legalAddress;
    }
    
    public String getActualAddress() {
        return actualAddress;
    }
    
    public void setActualAddress(String actualAddress) {
        this.actualAddress = actualAddress;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getDirectorName() {
        return directorName;
    }
    
    public void setDirectorName(String directorName) {
        this.directorName = directorName;
    }
    
    public String getDirectorPosition() {
        return directorPosition;
    }
    
    public void setDirectorPosition(String directorPosition) {
        this.directorPosition = directorPosition;
    }
    
    public String getAccountantName() {
        return accountantName;
    }
    
    public void setAccountantName(String accountantName) {
        this.accountantName = accountantName;
    }
    
    public String getBankName() {
        return bankName;
    }
    
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
    
    public String getBankAccount() {
        return bankAccount;
    }
    
    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }
    
    public String getCorrespondentAccount() {
        return correspondentAccount;
    }
    
    public void setCorrespondentAccount(String correspondentAccount) {
        this.correspondentAccount = correspondentAccount;
    }
    
    public String getBik() {
        return bik;
    }
    
    public void setBik(String bik) {
        this.bik = bik;
    }
}
