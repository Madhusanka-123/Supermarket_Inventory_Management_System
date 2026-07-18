# 🛒 Supermarket Inventory Management System

A Java console-based application designed to manage supermarket inventory efficiently. This project demonstrates the use of Object-Oriented Programming (OOP), Java Collections Framework, and fundamental data structures to perform inventory management tasks such as adding, updating, deleting, searching, sorting products, and monitoring low-stock items.

---

## 📖 Project Overview

The **Supermarket Inventory Management System** is a menu-driven console application developed in Java. It enables supermarket staff to maintain product records while ensuring that inventory is organized and products with low stock are identified quickly.

The application also includes input validation, automatic product ID generation, and an undo history mechanism to improve usability.

---

# ✨ Features

- Add new products to the inventory
- Auto-generate Product IDs
- Create custom Product IDs
- View complete inventory
- Search products by Product ID
- Update product information
- Update product stock quantity
- Update product price
- Delete products
- Sort products alphabetically
- Display lowest-stock product for restocking
- Undo recent action history
- Exception handling for invalid inputs
- Duplicate Product ID validation

---

# 🛠 Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Java Streams API
- Exception Handling

---

# 📚 Data Structures Used

| Data Structure | Purpose |
|---------------|---------|
| ArrayList | Stores all products |
| PriorityQueue | Finds the product with the lowest stock |
| Stack | Stores action history for Undo |
| Comparator | Sorts products alphabetically |
| Comparable | Defines default sorting based on stock quantity |

---

# 📂 Project Structure

```
SupermarketInventorySystem/
│
├── SupermarketSystem.java
└── README.md
```

---

# ⚙️ How the System Works

### 1. Add Product

The user can:

- Generate a Product ID automatically
- Enter a custom Product ID
- Enter product name
- Enter product price
- Enter stock quantity

The system validates duplicate IDs before saving.

---

### 2. View Inventory

Displays all available products including:

- Product ID
- Product Name
- Price
- Stock Quantity

---

### 3. Search Product

Users can search products by entering the Product ID.

If found, product details are displayed.

Otherwise,

```
Product not found.
```

---

### 4. Update Product

Users can update:

- Product Name
- Product Price
- Stock Quantity

The Priority Queue is automatically updated after changing stock.

---

### 5. Delete Product

Deletes a product using its Product ID.

The product is removed from:

- Inventory
- Restock Queue

---

### 6. Sort Inventory

Displays all products sorted alphabetically by product name.

---

### 7. Restock Alert

Uses a **Priority Queue** to identify the product with the lowest stock.

Example:

```
URGENT RESTOCK ALERT

Item with lowest stock:

ID: PRD-1005
Product: Milk
Stock: 3
```

---

### 8. Undo

Displays the last recorded action.

Example:

```
System Reverted Action:

Deleted Product: PRD-1003
```

---

# ▶️ Running the Project

## Clone Repository

```bash
git clone https://github.com/Madhusanka-123/Supermarket_Inventory_Management_System.git
```

## Move into Project Folder

```bash
cd Supermarket_Inventory_Management_System
```

## Compile

```bash
javac SupermarketSystem.java
```

## Run

```bash
java SupermarketSystem
```

---

# 📋 Main Menu

```
===========================================
   SUPERMARKET INVENTORY SYSTEM MENU
===========================================

1. Add New Product

2. View Full Inventory

3. Search Product by ID

4. Delete Product

5. Update Product Stock/Price

6. Sort Inventory by Name

7. Restock Alert

8. Undo Last Action

9. Exit System
```

---

# 💻 Object-Oriented Programming Concepts Used

- Class
- Object
- Encapsulation
- Constructors
- Getters & Setters
- Comparable Interface
- Method Overriding

---

# 📦 Java Collections Used

- ArrayList
- PriorityQueue
- Stack
- Comparator
- Streams API

---

# 🛡 Exception Handling

The application handles:

- Invalid menu choices
- Invalid numeric inputs
- Negative prices
- Negative stock quantities
- Duplicate Product IDs
- Product not found cases

---

# 🚀 Future Improvements

- Database connectivity (MySQL)
- User Login System
- Admin Dashboard
- Billing System
- Sales Report Generation
- Product Categories
- Barcode Scanner Support
- Supplier Management
- Customer Management
- JavaFX/Swing GUI
- File Storage
- Complete Undo/Redo functionality

---

# 📸 Sample Output

```
===========================================

SUPERMARKET INVENTORY SYSTEM MENU

===========================================

1. Add New Product

2. View Full Inventory

3. Search Product by ID

4. Delete Product

5. Update Product Stock/Price

6. Sort Inventory by Name

7. Restock Alert

8. Undo Last Action

9. Exit System

Enter Choice:
```

---

# 📈 Learning Outcomes

This project demonstrates:

- Java Programming
- Console Application Development
- Data Structures
- Collections Framework
- OOP Principles
- Input Validation
- Sorting Algorithms
- Searching Techniques
- Exception Handling
- Priority Queue Implementation

---

# 👨‍💻 Author

**Subodha Madhusanka**

Student | BICT Undergraduate

---

# ⭐ Support

If you found this project useful, please consider giving it a **⭐ Star** on GitHub.

Your support is greatly appreciated!

---

## 📄 License

This project is created for educational and learning purposes. You are free to use, modify, and improve it for academic or personal projects.
