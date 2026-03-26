package com.magic.domain;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;


@Entity
@Table(name = "builder_project")
public class Builderproject {
	
	public enum Status { PENDING, APPROVED, REJECTED }
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // -------------------------------
    // Basic Details
    // -------------------------------

    @Column(nullable = false)
    private String listingType; // sell, rent, pg

    @Column(nullable = false)
    private String propertyCategory; // residential, commercial

    @Column(nullable = false)
    private String projectName;

    @Column(nullable = false)
    private String builderName;

    @Column(columnDefinition = "TEXT")
    private String description;

    // -------------------------------
    // Location Details
    // -------------------------------

    @Column(nullable = false)
    private String city;
    
    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String locality;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String pincode;

    @Column(nullable = false)
    private String state;

    @Column(nullable = false)
    private Double price;
    // -------------------------------
    // Property Profile
    // -------------------------------

    
    private boolean featured = false;
    
    private Double projectSize;

    private String projectType;

    private Integer totalUnits;

    private Integer totalTowers;

    private YearMonth launchDate;

    private YearMonth completionDate;

    private String projectStatus;

    // -------------------------------
    // Media (Store file paths only)
    // -------------------------------
    
    @Transient
    private List<MultipartFile> projectImageFiles;

    @Transient
    private MultipartFile projectVideoFile;

    // DB storage
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String projectImages;

    @Lob
    @Column(columnDefinition = "LONGTEXT")

    private String projectVideos;

    private String brochurePath;

    private String floorPlanPath;

    private String masterPlanPath;
    
    
    @Transient
    private MultipartFile brochureFile;

    @Transient
    private MultipartFile floorPlanFile;

    @Transient
    private MultipartFile masterPlanFile;

    // -------------------------------
    // RERA Details
    // -------------------------------

    private Boolean reraRegistered;

    private String reraId;

    private LocalDate reraApprovalDate;

    // -------------------------------
    // Contact Information
    // -------------------------------

    @Column(nullable = false)
    private String contactPersonName;

    @Column(nullable = false)
    private String contactEmail;

    @Column(nullable = false)
    private String contactPhone;

    private String alternatePhone;

    private String website;

    // -------------------------------
    // Audit Fields
    // -------------------------------

    private LocalDate createdDate;

    private LocalDate updatedDate;
    
	
	@Enumerated(EnumType.STRING)
	private Status approvalStatus = Status.PENDING;
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getListingType() {
        return listingType;
    }

    public void setListingType(String listingType) {
        this.listingType = listingType;
    }

    public String getPropertyCategory() {
        return propertyCategory;
    }

    public void setPropertyCategory(String propertyCategory) {
        this.propertyCategory = propertyCategory;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getBuilderName() {
        return builderName;
    }

    public void setBuilderName(String builderName) {
        this.builderName = builderName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
    
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
    
    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getProjectSize() {
        return projectSize;
    }

    public void setProjectSize(Double projectSize) {
        this.projectSize = projectSize;
    }

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public Integer getTotalUnits() {
        return totalUnits;
    }

    public void setTotalUnits(Integer totalUnits) {
        this.totalUnits = totalUnits;
    }

    public Integer getTotalTowers() {
        return totalTowers;
    }

    public void setTotalTowers(Integer totalTowers) {
        this.totalTowers = totalTowers;
    }

    public YearMonth getLaunchDate() {
        return launchDate;
    }

    public void setLaunchDate(YearMonth launchDate) {
        this.launchDate = launchDate;
    }

    public YearMonth getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(YearMonth completionDate) {
        this.completionDate = completionDate;
    }

    public String getProjectStatus() {
        return projectStatus;
    }

    public void setProjectStatus(String projectStatus) {
        this.projectStatus = projectStatus;
    }
    
    // Images
    public List<MultipartFile> getProjectImageFiles() {
        return projectImageFiles;
    }

    public void setProjectImageFiles(List<MultipartFile> projectImageFiles) {
        this.projectImageFiles = projectImageFiles;
    }

    // Video
    public MultipartFile getProjectVideoFile() {
        return projectVideoFile;
    }

    public void setProjectVideoFile(MultipartFile projectVideoFile) {
        this.projectVideoFile = projectVideoFile;
    }

    // DB Storage

    public String getProjectImages() {
        return projectImages;
    }

    public void setProjectImages(String projectImages) {
        this.projectImages = projectImages;
    }

    public String getProjectVideos() {
        return projectVideos;
    }

    public void setProjectVideos(String projectVideos) {
        this.projectVideos = projectVideos;
    }

    public String getBrochurePath() {
        return brochurePath;
    }

    public void setBrochurePath(String brochurePath) {
        this.brochurePath = brochurePath;
    }

    public String getFloorPlanPath() {
        return floorPlanPath;
    }

    public void setFloorPlanPath(String floorPlanPath) {
        this.floorPlanPath = floorPlanPath;
    }

    public String getMasterPlanPath() {
        return masterPlanPath;
    }

    public void setMasterPlanPath(String masterPlanPath) {
        this.masterPlanPath = masterPlanPath;
    }

    public Boolean getReraRegistered() {
        return reraRegistered;
    }
    
    // Brochure
    public MultipartFile getBrochureFile() {
        return brochureFile;
    }

    public void setBrochureFile(MultipartFile brochureFile) {
        this.brochureFile = brochureFile;
    }

    // Floor Plan
    public MultipartFile getFloorPlanFile() {
        return floorPlanFile;
    }

    public void setFloorPlanFile(MultipartFile floorPlanFile) {
        this.floorPlanFile = floorPlanFile;
    }

    // Master Plan
    public MultipartFile getMasterPlanFile() {
        return masterPlanFile;
    }

    public void setMasterPlanFile(MultipartFile masterPlanFile) {
        this.masterPlanFile = masterPlanFile;
    }

    // Project Images (Multiple Files)
    

    public void setReraRegistered(Boolean reraRegistered) {
        this.reraRegistered = reraRegistered;
    }

    public String getReraId() {
        return reraId;
    }

    public void setReraId(String reraId) {
        this.reraId = reraId;
    }

    public LocalDate getReraApprovalDate() {
        return reraApprovalDate;
    }

    public void setReraApprovalDate(LocalDate reraApprovalDate) {
        this.reraApprovalDate = reraApprovalDate;
    }

    public String getContactPersonName() {
        return contactPersonName;
    }

    public void setContactPersonName(String contactPersonName) {
        this.contactPersonName = contactPersonName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getAlternatePhone() {
        return alternatePhone;
    }

    public void setAlternatePhone(String alternatePhone) {
        this.alternatePhone = alternatePhone;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        this.updatedDate = updatedDate;
    }
    
    public Status getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(Status approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
    
    public boolean isFeatured() {
        return featured;
    }
    
    public void setFeatured(boolean featured) {
        this.featured = featured;
    }

}

