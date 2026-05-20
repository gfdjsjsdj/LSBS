package com.lsbs.model;

import java.io.Serializable;

/**
 * Category Entity for grouping services.
 */
public class Category implements Serializable {
    private int id;
    private String name;
    private String description;
    private String imagePath;

    public Category() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}
