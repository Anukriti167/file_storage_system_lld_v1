package com.anukriti.file_storage_system.model;

public class FileNode extends FileSystemNode{
    private long size;

    public FileNode(String name, long size, FolderNode parent){
        super(name, parent);
        this.size = size;
    }

    @Override
    public long getSize() {
        return 0;
    }
}
