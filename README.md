First Java CRUD REST
Student ID: 73414

Run Application
Clone the repository

Open the project in IntelliJ IDEA

Start the application:

.\mvnw.cmd spring-boot:run
Open:
http://localhost:8080

API Endpoints
Get all contacts
GET /api/contacts

Get contact by ID
GET /api/contacts/{id}

Create contact
POST /api/contacts

Update contact
PUT /api/contacts/{id}

Delete contact
DELETE /api/contacts/{id}

Filter contacts
GET /api/contacts?name=John

Application information
GET /api/info

Example Response
{
  "id": 1,
  "name": "Priveledge 73402",
  "email": "73402@example.com"
}
Documentation
Screenshots are available in the doc extended folder.
