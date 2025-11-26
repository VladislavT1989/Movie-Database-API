# Movie-Database-API

This project is a Spring Boot RESTful API for managing movie information, including details about movies, their associated actors, and genres. It provides a robust backend for a movie catalog system, allowing for CRUD (Create, Read, Update, Delete) operations on these entities.

## Features

   - Movie Management: Create, retrieve, update, and delete movie entries.
   - Actor Management: Manage actors and link them to movies.
   - Genre Management: Organize movies by various genres.
   - Relationship Handling: Seamlessly manage many-to-many relationships between movies, actors, and genres.
   - Validation & Error Handling: Robust validation for incoming requests and custom exception handling for clear error messages.
   - Static HTML Interface: A simple HTML page for quick Browse of main GET endpoints (bonus functionality).

## Prerequisites

   - Java 17+
   - Maven 3.6+
   - PostMan desktop app

## Database Configuration

This project uses JPA with Hibernate to interact with a SQLite database. SQLite is a file-based, embedded database, meaning it doesn't require a separate server process and stores all data in a single file within your project or a specified location.

## Installation

### Cloning the Repository
```bash
# Clone the repository
git clone https://gitea.kood.tech/Vladislav_Tjagunovits/kmdb.git

# Navigate to the project directory
cd kmdb
```

### Build the project:

```bash

    mvn clean install
    mvn spring-boot:run
```

The application will start on http://localhost:8080 by default.

### Postman Collection
Import postman/Movie_Database_API.postman_collection.json into Postman.
Use http://localhost:8080 as base URL.