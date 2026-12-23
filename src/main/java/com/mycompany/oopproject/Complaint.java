/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopproject;

/**
 *
 * @author user
 */
import java.time.LocalDate;
public class Complaint {
    private String complaintId;
    private String description;
    private LocalDate complaintDate;
    private String status;
    private String category;
    public Complaint() {
    }
    public Complaint(String complaintId, String description, String category) {
        this.complaintId = complaintId;
        this.description = description;
        this.category = category;
        this.complaintDate = LocalDate.now();
        this.status = "Pending";
    }
    public void submitComplaint() {
        this.complaintDate = LocalDate.now();
        this.status = "Submitted";
        System.out.println("Complaint " + complaintId + " submitted successfully.");
    }
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Complaint " + complaintId + " status updated to: " + newStatus);
    }
    public void viewComplaintDetails() {
        System.out.println(" Complaint Details ");
        System.out.println("Complaint ID : " + complaintId);
        System.out.println("Description  : " + description);
        System.out.println("Date         : " + complaintDate);
        System.out.println("Status       : " + status);
        System.out.println("Category     : " + category);
    }
    public String getComplaintId() {
        return complaintId;
    }
    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LocalDate getComplaintDate() {
        return complaintDate;
    }
    public void setComplaintDate(LocalDate complaintDate) {
        this.complaintDate = complaintDate;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getDetails() {
        return "Complaint ID : " + complaintId
                + "\nDescription  : " + description
                + "\nDate         : " + complaintDate
                + "\nStatus       : " + status
                + "\nCategory     : " + category;
    }
}