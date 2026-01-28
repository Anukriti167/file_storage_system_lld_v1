package com.anukriti.file_storage_system.model;

public abstract class FileSystemNode {
    protected String name;
    protected FolderNode parent;

    public FileSystemNode(String name, FolderNode parent){
        this.name = name;
        this.parent = parent;
    }

    public String getName(){
        return name;
    }

    public abstract long getSize();
}
