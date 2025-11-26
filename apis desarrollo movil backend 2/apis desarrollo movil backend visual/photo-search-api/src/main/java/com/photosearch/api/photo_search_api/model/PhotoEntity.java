package com.photosearch.api.photo_search_api.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PhotoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String label;
    private String address;
    private String imagePath;

    public PhotoEntity() {}

    public PhotoEntity(String label, String address, String imagePath) {
        this.label = label;
        this.address = address;
        this.imagePath = imagePath;
    }

    public Long getId() { return id; }
    public String getLabel() { return label; }
    public String getAddress() { return address; }
    public String getImagePath() { return imagePath; }

    public void setLabel(String label) { this.label = label; }
    public void setAddress(String address) { this.address = address; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}
