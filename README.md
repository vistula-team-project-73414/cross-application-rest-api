GLOW BEAUTY BOUTIQUE
Cross-Application REST API Integration

1. Student Information

Student ID: 73414
Partner Student ID: 73198


2. Application Description

Glow Beauty Boutique is a web application I developed using Java, Spring Boot, and Vaadin.

The application allows users to add, view, update, and delete beauty products. PostgreSQL is used to store product information.

I integrated my application with Marketplace A, which was developed by my partner.

Both applications communicate through REST APIs and retrieve products from each other.

Each application has its own database.


3. My Deployed Application

https://cross-application-rest-api.onrender.com/


4. Partner's Deployed Application

https://edward-73198.github.io/cross-app-marketplace-a/


5. Partner's GitHub Repository

https://github.com/Edward-73198/cross-app-marketplace-a


6. REST API Documentation

My REST API:

https://cross-application-rest-api.onrender.com/products

Available endpoints:

GET /products
Retrieve all products.

GET /products/{id}
Retrieve a product by ID.

POST /products
Create a product.

PUT /products/{id}
Update a product.

DELETE /products/{id}
Delete a product.


Example GET request:

GET /products

Example JSON response:

[
  {
    "id": 1,
    "name": "Rose Face Cream",
    "description": "Hydrating facial moisturizer",
    "price": 19.99,
    "category": "Skincare"
  }
]


Example POST request:

POST /products

Content-Type: application/json

{
  "name": "Vitamin C Serum",
  "description": "Brightening facial serum",
  "price": 29.99,
  "category": "Skincare"
}


Partner's REST API:

https://cross-app-marketplace-a.onrender.com/api/products

Example GET request:

GET /api/products

Example JSON response:

[
  {
    "id": 1,
    "name": "laptop",
    "description": "Gaming laptop",
    "price": 999.99
  },
  {
    "id": 2,
    "name": "mouse",
    "description": "wireless mouse",
    "price": 89.99
  }
]


7. Architecture Diagram

Glow Beauty Boutique and Marketplace A are independent applications.

Each application has its own backend and database.

They communicate through REST APIs using JSON.

Architecture:

[Marketplace A Web Interface]
             |
             v
[Marketplace A Backend] -------- [Marketplace A Database]
             |
             |
      REST API / JSON
       Both Directions
             |
             |
[Glow Beauty Boutique Backend] --- [PostgreSQL Database]
             ^
             |
[Glow Beauty Boutique Web Interface]


8. Instructions for Running Locally

Requirements:

Java 21
Git
IntelliJ IDEA

Step 1: Clone the repository.

git clone -b glow-beauty-store https://github.com/vistula-team-project-73414/cross-application-rest-api.git

Step 2: Open the project in IntelliJ IDEA.

Step 3: Open the terminal and run:

.\mvnw.cmd spring-boot:run

Step 4: Open the application:

http://localhost:8080


9. Screenshots Demonstrating Local and External Data

Screenshot 1: My Products
screenshots/My products.png

Screenshot 2: REST API JSON Response
screenshots/glow-api.png

Screenshot 3: My Products in Partner's Marketplace
screenshots/My products in partners marketplace.png

Screenshot 4: Partner Products in My Marketplace
screenshots/Partner product in my marketplace.png
