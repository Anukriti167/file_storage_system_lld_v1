package com.anukriti.file_storage_system.model;

import java.util.ArrayList;
import java.util.List;

public class FolderNode extends FileSystemNode{
    private List<FileSystemNode> children = new ArrayList<>();

    public FolderNode(String name, FolderNode parent){
        super(name, parent);
    }

    @Override
    public long getSize() {
        long total = 0;
        for (FileSystemNode node: children){
            total += node.getSize();
        }
        return total;
    }

    public void addChild(FileSystemNode node){
        children.add(node);
    }

    public List<FileSystemNode> getChildren(){
        return children;
    }


}
