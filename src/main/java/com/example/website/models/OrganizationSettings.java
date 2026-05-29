package com.example.website.models;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "organization_settings")
public class OrganizationSettings {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "organization_type", nullable = false, length = 50)
    private String organizationType; // "IP" или "OOO"
    
    @Column(name = "organization_name", nullable = false)
    private String organizationName;
    
    @Column(name = "inn", nullable = false, length = 12)
    private String inn;
    
    @Column(name = "ogrn", length = 15)
    private String ogrn;
    
    @Column(name = "address", nullable = false, length = 500)
    private String address;
    
    @Column(name = "phone", length = 20)
    private String phone;
    
    @Column(name = "email", length = 100)
    private String email;
    
    @Column(name = "director_name")
    private String directorName;
    
    @Column(name = "accountant_name")
    private String accountantName;
    
    @Column(name = "bank_name")
    private String bankName;
    
    @Column(name = "bik", length = 9)
    private String bik;
    
    @Column(name = "checking_account", length = 20)
    private String checkingAccount;
    
    @Column(name = "correspondent_account", length = 20)
    private String correspondentAccount;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors
    public OrganizationSettings() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getOrganizationType() {
        return organizationType;
    }
    
    public void setOrganizationType(String organizationType) {
        this.organizationType = organizationType;
    }
    
    public String getOrganizationName() {
        return organizationName;
    }
    
    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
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
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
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
    
    public String getBik() {
        return bik;
    }
    
    public void setBik(String bik) {
        this.bik = bik;
    }
    
    public String getCheckingAccount() {
        return checkingAccount;
    }
    
    public void setCheckingAccount(String checkingAccount) {
        this.checkingAccount = checkingAccount;
    }
    
    public String getCorrespondentAccount() {
        return correspondentAccount;
    }
    
    public void setCorrespondentAccount(String correspondentAccount) {
        this.correspondentAccount = correspondentAccount;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
