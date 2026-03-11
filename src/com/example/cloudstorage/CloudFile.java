package com.example.cloudstorage;

import java.io.Serializable;

public class CloudFile implements Serializable {
    private static final long serialVersionUID = 1L;  // Добавлено
    
    private String id;
    private String name;
    private String path;
    private long size;
    private long lastModified;
    private boolean isDirectory;
    
    public CloudFile() {}
    
    public CloudFile(String name, String path, boolean isDirectory) {
        this.name = name;
        this.path = path;
        this.isDirectory = isDirectory;
        this.lastModified = System.currentTimeMillis();
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    
    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }
    
    public long getLastModified() { return lastModified; }
    public void setLastModified(long lastModified) { this.lastModified = lastModified; }
    
    public boolean isDirectory() { return isDirectory; }
    public void setDirectory(boolean directory) { isDirectory = directory; }
}