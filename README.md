# Task 2: First Spring Boot REST API

## Description
This is a Java Spring Boot application created for Task 2. It is a REST API that manages "Products" (creating, reading, updating, and deleting them). It uses an H2 in-memory database to store data while the app is running.

## Technologies Used
* **Java**
* **Spring Boot** (Web, Data JPA)
* **H2 Database**
* **Swagger UI**

## How to Run the App
1.  Clone this repository to your computer.
2.  Open the folder in **IntelliJ IDEA**.
3.  Run the file `FirstRestApiSpringApplication.java`.
4.  The server will start at `http://localhost:8080`.

---

## API Documentation & Screenshots

You can test the API using **Postman** or **Swagger**. Below are the details for each function.

### 1. Postman

* URL: `http://localhost:8080/api/v1/products`

![img_7.png](img_7.png)

### 2. Create a Product (POST)
Creates a new product in the database.

* **Method:** POST
* **URL:** `http://localhost:8080/api/v1/products`
* **Body (JSON):**
    ```json
    {
      "name": "barbie1"
    }
    ```
    ![img.png](img.png)


### 3. Get All Products (GET)
Retrieves a list of all products saved in the database.

* **Method:** GET
* **URL:** `http://localhost:8080/api/v1/products`

    ![img_1.png](img_1.png)

### 4. Get Product by ID (GET)
Retrieves a specific product using its unique ID.

* **Method:** GET
* **URL:** `http://localhost:8080/api/v1/products/1`

![img_3.png](img_3.png)

### 5. Update a Product (PUT)
Updates the name of an existing product.

* **Method:** PUT
* **URL:** `http://localhost:8080/api/v1/products/1`
* **Body (JSON):**
    ```json
    {
      "name": "barbie2"
    }
    ```

 ![img_2.png](img_2.png)

### 6. Delete a Product (DELETE)
Removes a product from the database.

* **Method:** DELETE
* **URL:** `http://localhost:8080/api/v1/products/2`

![img_4.png](img_4.png)
---

## Database View (H2 Console)
You can view the database tables directly in the browser.

* **URL:** `http://localhost:8080/console`
* **JDBC URL:** `jdbc:h2:mem:testdb`
* **User:** `sa`
* **Password:** (Leave blank)

![img_8.png](img_8.png)