package com.centurion.campusbooking.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "venues")
public class Venue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category;

    private Integer capacity;

    private Boolean approvalRequired = false;

    private String location;

    private String type;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String image;

    private String equipment; // Stored as CSV

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    
    public List<String> getEquipment() { 
        if (this.equipment == null || this.equipment.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(this.equipment.split(",")));
    }
    
    public void setEquipment(List<String> equipment) { 
        if (equipment == null || equipment.isEmpty()) {
            this.equipment = null;
        } else {
            this.equipment = String.join(",", equipment);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Boolean getApprovalRequired() { return approvalRequired; }
    public void setApprovalRequired(Boolean approvalRequired) { this.approvalRequired = approvalRequired; }
}
