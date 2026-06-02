# Clothing Store Management System

A Java-based console application designed to manage a clothing store inventory with persistent file storage. This project demonstrates core Object-Oriented Programming (OOP) concepts, advanced file Input/Output (I/O) operations, and custom exception handling in Java.

## Features

- **Persistent Storage**: Automatically loads store data and inventory from a text file on startup and saves updates back to the file upon exit.
- **Dynamic Array Resizing**: Adds items to the inventory dynamically by allocating memory on the fly without hardcoded array limits.
- **Data Validation & Duplicate Prevention**: Validates file integrity and throws an exception if a user attempts to add a garment with an existing SKU (Stock Keeping Unit).
- **Robust File Parsing**: Implements structured stream reading/writing techniques matching custom data patterns.

## Class Overview

The project is structured into three distinct classes:

1. **`Garment`**: Represents an individual clothing item.
   - **Attributes**: `type` (String, e.g., shirt/pants), `sku` (int), `price` (int).
   - Features a file-reading constructor that accepts an active `Scanner` to pull properties sequentially from a line.
   - Features an `addToFile(PrintWriter writer)` method to append its state as a single text line into an open file.

2. **`ClothingStore`**: Manages the overarching inventory system.
   - **Attributes**: `storeName` (String), `garments` (Array of `Garment`).
   - Handles the initial parsing of the file and instantiates the internal `Garment` database.
   - Includes `addGarment(...)` which checks for duplicate SKUs before safely expanding the array and appending the item.
   - Overwrites the text file using `saveInFile(String fileName)` to maintain the latest inventory state.

3. **`Main`**: The execution entry point.
   - Initializes the store by targeting `store_data.txt`.
   - Prompts the user via console input to enter exactly 4 new items.
   - Safely handles duplicate SKU exceptions by alerting the user and re-prompting for the current entry slot.
   - Triggers the file serialization system upon completion.

## File Format (`store_data.txt`)

The application saves data in a space-delimited text format:
```text
[Store_Name] [Total_Garment_Count]
[Item_Type] [SKU] [Price]
[Item_Type] [SKU] [Price]
...
