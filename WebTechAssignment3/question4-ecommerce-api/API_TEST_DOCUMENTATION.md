# E-Commerce API - Test Documentation

## API Information
**Controller**: `ProductController.java`  
**Base URL**: `/api/products`  
**Description**: REST Controller for E-Commerce Product Management with Advanced Filtering

---

## Sample Data
The API is initialized with 11 products across 5 categories:
- **Electronics**: iPhone 15 Pro, Samsung Galaxy S24, MacBook Pro M3
- **Clothing**: Nike Air Max, Adidas T-Shirt, Levi's Jeans
- **Home**: Dyson Vacuum, KitchenAid Mixer
- **Books**: Clean Code Book (out of stock), Spring Boot Guide
- **Sports**: Yoga Mat

---

## API Endpoints

### 1. Get All Products (with Pagination)
**Endpoint**: `GET /api/products?page={page}&limit={limit}`  
**Description**: Retrieves all products with optional pagination

**Request** (Default: page=0, limit=10):
```http
GET http://localhost:8080/api/products
```

**Request** (With pagination):
```http
GET http://localhost:8080/api/products?page=0&limit=5
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns first 5 products
```json
[
  {
    "productId": 1,
    "name": "iPhone 15 Pro",
    "description": "Latest Apple smartphone with A17 chip",
    "price": 999.99,
    "category": "Electronics",
    "stockQuantity": 50,
    "brand": "Apple"
  }
  // ... (4 more products)
]
```

**Additional Test Cases**:
- `?page=1&limit=5` → Returns products 6-10
- `?page=2&limit=5` → Returns product 11
- `?page=10&limit=10` → Returns empty array (beyond size)

---

### 2. Get Product by ID
**Endpoint**: `GET /api/products/{productId}`  
**Description**: Retrieves a specific product by its ID

**Request**:
```http
GET http://localhost:8080/api/products/1
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "productId": 1,
  "name": "iPhone 15 Pro",
  "description": "Latest Apple smartphone with A17 chip",
  "price": 999.99,
  "category": "Electronics",
  "stockQuantity": 50,
  "brand": "Apple"
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `GET /api/products/999`

---

### 3. Get Products by Category
**Endpoint**: `GET /api/products/category/{category}`  
**Description**: Retrieves all products in a specific category

**Request**:
```http
GET http://localhost:8080/api/products/category/Electronics
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns 3 electronic products

**Additional Test Cases**:
- `/category/Clothing` → Returns 3 clothing items
- `/category/Home` → Returns 2 home items
- `/category/Books` → Returns 2 books
- `/category/Sports` → Returns 1 sports item

---

### 4. Get Products by Brand
**Endpoint**: `GET /api/products/brand/{brand}`  
**Description**: Retrieves all products from a specific brand

**Request**:
```http
GET http://localhost:8080/api/products/brand/Apple
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns 2 Apple products (iPhone, MacBook)

**Additional Test Cases**:
- `/brand/Nike` → Returns Nike Air Max
- `/brand/Samsung` → Returns Samsung Galaxy S24

---

### 5. Search Products by Keyword
**Endpoint**: `GET /api/products/search?keyword={keyword}`  
**Description**: Searches products by keyword in name or description

**Request**:
```http
GET http://localhost:8080/api/products/search?keyword=phone
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns products containing "phone" (iPhone, Samsung)

**Additional Test Cases**:
- `?keyword=book` → Returns 2 books
- `?keyword=shoe` → Returns Nike Air Max (shoes)
- `?keyword=xyz` → Returns empty array

---

### 6. Get Products by Price Range
**Endpoint**: `GET /api/products/price-range?min={min}&max={max}`  
**Description**: Retrieves products within a specified price range

**Request**:
```http
GET http://localhost:8080/api/products/price-range?min=0&max=100
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns products priced between $0-$100

**Additional Test Cases**:
- `?min=500&max=1000` → Returns products in $500-$1000 range
- `?min=1000&max=2000` → Returns MacBook Pro and iPhone
- `?min=0&max=50` → Returns lower-priced items

---

### 7. Get In-Stock Products
**Endpoint**: `GET /api/products/in-stock`  
**Description**: Retrieves all products with stock quantity > 0

**Request**:
```http
GET http://localhost:8080/api/products/in-stock
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns 10 in-stock products (excludes Clean Code Book which has 0 stock)

---

### 8. Add New Product
**Endpoint**: `POST /api/products`  
**Description**: Adds a new product to the catalog

**Request**:
```http
POST http://localhost:8080/api/products
Content-Type: application/json

{
  "name": "Sony Headphones",
  "description": "Noise-cancelling wireless headphones",
  "price": 299.99,
  "category": "Electronics",
  "stockQuantity": 40,
  "brand": "Sony"
}
```

**Expected Response**:
- **Status Code**: `201 Created`
- **Response Body**:
```json
{
  "productId": 12,
  "name": "Sony Headphones",
  "description": "Noise-cancelling wireless headphones",
  "price": 299.99,
  "category": "Electronics",
  "stockQuantity": 40,
  "brand": "Sony"
}
```

---

### 9. Update Product
**Endpoint**: `PUT /api/products/{productId}`  
**Description**: Updates all information for an existing product

**Request**:
```http
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
  "name": "iPhone 15 Pro Max",
  "description": "Latest Apple smartphone with A17 chip and larger screen",
  "price": 1099.99,
  "category": "Electronics",
  "stockQuantity": 45,
  "brand": "Apple"
}
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**: Returns updated product

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `PUT /api/products/999`

---

### 10. Update Stock Quantity
**Endpoint**: `PATCH /api/products/{productId}/stock?quantity={quantity}`  
**Description**: Updates only the stock quantity of a product

**Request**:
```http
PATCH http://localhost:8080/api/products/1/stock?quantity=100
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**: Returns product with updated stock

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `PATCH /api/products/999/stock?quantity=100`

---

### 11. Delete Product
**Endpoint**: `DELETE /api/products/{productId}`  
**Description**: Deletes a product from the catalog

**Request**:
```http
DELETE http://localhost:8080/api/products/1
```

**Expected Response** (Success):
- **Status Code**: `204 No Content`

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `DELETE /api/products/999`

---

## Testing Instructions

### Using cURL

#### Test 1: Get All Products
```bash
curl -X GET http://localhost:8080/api/products
```

#### Test 2: Get Products with Pagination
```bash
curl -X GET "http://localhost:8080/api/products?page=0&limit=5"
```

#### Test 3: Get Product by ID
```bash
curl -X GET http://localhost:8080/api/products/1
```

#### Test 4: Get by Category
```bash
curl -X GET http://localhost:8080/api/products/category/Electronics
```

#### Test 5: Get by Brand
```bash
curl -X GET http://localhost:8080/api/products/brand/Apple
```

#### Test 6: Search by Keyword
```bash
curl -X GET "http://localhost:8080/api/products/search?keyword=phone"
```

#### Test 7: Get by Price Range
```bash
curl -X GET "http://localhost:8080/api/products/price-range?min=0&max=100"
```

#### Test 8: Get In-Stock Products
```bash
curl -X GET http://localhost:8080/api/products/in-stock
```

#### Test 9: Add New Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Sony Headphones","description":"Noise-cancelling wireless headphones","price":299.99,"category":"Electronics","stockQuantity":40,"brand":"Sony"}'
```

#### Test 10: Update Product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"iPhone 15 Pro Max","description":"Latest Apple smartphone","price":1099.99,"category":"Electronics","stockQuantity":45,"brand":"Apple"}'
```

#### Test 11: Update Stock
```bash
curl -X PATCH "http://localhost:8080/api/products/1/stock?quantity=100"
```

#### Test 12: Delete Product
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

### Using Postman

1. **Import Collection**: Create a new collection named "E-Commerce API"
2. **Add Base URL**: Set variable `{{baseUrl}}` to `http://localhost:8080`
3. **Add Requests**: Create requests for each endpoint
4. **Test Scenarios**: Test CRUD operations, filtering, and pagination

### Using Browser (GET requests only)

- Get All Products: `http://localhost:8080/api/products`
- Get by Category: `http://localhost:8080/api/products/category/Electronics`
- Search by Keyword: `http://localhost:8080/api/products/search?keyword=phone`
- Price Range: `http://localhost:8080/api/products/price-range?min=0&max=100`

---

## Expected Test Results

| Test Case | Expected Result |
|-----------|----------------|
| Get all products (default) | Returns first 10 products |
| Get products (page=0, limit=5) | Returns products 1-5 |
| Get product ID 1 | Returns "iPhone 15 Pro" |
| Get Electronics category | Returns 3 products |
| Get Apple brand | Returns 2 products |
| Search "phone" | Returns 2 smartphones |
| Price range $0-$100 | Returns affordable items |
| Get in-stock products | Returns 10 products (excludes Clean Code Book) |
| Add new product | Returns 201 with product ID 12 |
| Update product ID 1 | Returns 200 with updated data |
| Update stock of product 1 | Returns 200 with new stock quantity |
| Delete product ID 1 | Returns 204 No Content |

---

## Notes
- This API uses in-memory storage, so data resets on server restart
- Product IDs are auto-incremented starting from 1
- Pagination uses zero-based indexing (page=0 is first page)
- Default pagination: page=0, limit=10
- Search is case-insensitive and searches both name and description
- Clean Code Book (ID 9) is initialized with 0 stock
- PATCH updates only stock quantity, PUT updates all fields
