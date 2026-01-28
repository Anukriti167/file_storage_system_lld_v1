# File Storage System – Low Level Design (LLD)

## 📌 Overview

This project demonstrates the **Low Level Design (LLD)** of a **File Storage System**, similar to a simplified version of **Google Drive / Dropbox**. The focus is on clean object-oriented design, extensibility, and interview-ready structure rather than real disk or cloud storage.

The system is implemented **in-memory** and supports basic file and folder operations.

---

## 🎯 Goals

* Model files and folders in a hierarchical structure
* Support common file system operations
* Demonstrate solid OOP principles

---

## 🧩 Functional Requirements

The system should support the following:

### 📁 Folder Operations

* Create a folder inside another folder
* Delete a folder (recursive delete)
* List contents of a folder
* Calculate total size of a folder (including nested files)

### 📄 File Operations

* Upload a file to a folder
* Delete a file
* Read file metadata (name, size)

---

## 🚫 Non-Functional Requirements

* No authentication or authorization
* No concurrency handling
* No persistence (in-memory only)
* No actual disk or cloud storage integration

---

## 📐 Design Approach

### Core Design Principles

* **Single Responsibility Principle**
* **Open–Closed Principle**
* Clear separation of concerns
* Easy extensibility for future features

### Key Concepts

* Tree-based structure (Composite Pattern)
* Common abstraction for File and Folder
* Central service to manage operations

---

## ⚠️ Assumptions & Constraints

* File and folder names are unique within the same folder
* Root folder always exists
* Deleting a folder deletes all its contents
* Folder size = sum of all nested file sizes

---

## 🧪 Edge Cases Handled

* Duplicate file/folder names in same directory
* Deleting non-existing files or folders
* Empty folders

---

## 🔄 Optional Enhancements (Interview Follow-ups)

These are **not implemented**, but design allows easy extension:

* File search by name
* File versioning
* Permissions (read/write)
* Move or copy files
* Soft delete (Trash)
* Multi-user support

---

## ✅ Summary

This design provides:

* Clean OOP structure
* Interview-friendly clarity
* Strong foundation for extensions

Perfect for **LLD interviews** and **object-oriented design discussions**.

---
