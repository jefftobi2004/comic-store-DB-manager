# Comic Store Manager

**Comic Store Manager** is a desktop application developed in **Java Swing** for managing a comic book store.  
It provides user authentication, profile management, and a full set of administrative operations for managing comics in a connected **MySQL** database.

## Overview
The project demonstrates the integration of a Java Swing interface with a relational database to manage business logic efficiently.  
The database layer includes **stored procedures**, **functions**, and **triggers** to handle operations such as automatic point calculation, discount application, and data consistency.

## Features
- User login and profile viewing  
- Admin CRUD operations (Create, Read, Update, Delete) on comic data  
- Automatic business logic via MySQL triggers and stored routines  
- Real-time database updates through Java–MySQL connectivity  
- Intuitive, desktop-based interface built with Swing components  

## Technologies Used
- **Java Swing** — for UI development  
- **MySQL** — for database storage and business logic  
- **JDBC** — for database connectivity  
- **Stored Procedures, Functions, and Triggers** — for backend automation  

## Database Structure
Key tables include:
- `clients`  
- `authors`  
- `franchises`  
- `comics`  
- `orders`  
- `order_items`  

Supporting business logic:
- 3 **stored procedures**  
- 3 **triggers**  
- 1 **function** for calculating fidelity points  
