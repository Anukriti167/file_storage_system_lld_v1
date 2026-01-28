package com.anukriti.file_storage_system.service;

import com.anukriti.file_storage_system.model.FileNode;
import com.anukriti.file_storage_system.model.FolderNode;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Getter
@Service
public class FileStorageService {
    private final FolderNode root;

    public FileStorageService(){
        this.root = new FolderNode("root", null);
    }

    public void addFile(FolderNode folder, String name, long size){
        folder.addChild(new FileNode(name, size, folder));
    }

    public void addFolder(FolderNode parent, String name){
        parent.addChild(new FolderNode(name, parent));
    }
}
