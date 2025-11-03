package com.vehicle.maintenance.model;

import jakarta.persistence.*;

@Entity
@Table(name = "assigned_paper")
public class AssignedPaper {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String paperTitle;

    private String pdfUrl;

    @Column(length = 500)
    private String remarks;

    // 🧱 Constructors
    public AssignedPaper() {}

    public AssignedPaper(Long userId, String paperTitle, String pdfUrl, String remarks) {
        this.userId = userId;
        this.paperTitle = paperTitle;
        this.pdfUrl = pdfUrl;
        this.remarks = remarks;
    }

    // 🔧 Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getPaperTitle() {
        return paperTitle;
    }

    public void setPaperTitle(String paperTitle) {
        this.paperTitle = paperTitle;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
