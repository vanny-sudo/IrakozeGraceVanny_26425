# Restaurant API - Test Documentation

## API Information
**Controller**: `MenuController.java`  
**Base URL**: `/api/menu`  
**Description**: REST Controller for Restaurant Menu Management

---

## Sample Data
The API is initialized with 9 menu items across 4 categories:
- **Appetizers**: Caesar Salad ($8.99), Mozzarella Sticks ($7.99)
- **Main Courses**: Grilled Salmon ($22.99), Beef Steak ($28.99), Chicken Alfredo ($16.99)
- **Desserts**: Chocolate Lava Cake ($9.99), Tiramisu ($8.99)
- **Beverages**: Fresh Orange Juice ($4.99), Iced Coffee ($3.99)

**Note**: Not all items are available (some are marked as unavailable)

---

## API Endpoints

### 1. Get All Menu Items
**Endpoint**: `GET /api/menu`  
**Description**: Retrieves all menu items

**Request**:
```http
GET http://localhost:8080/api/menu
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
[
  {
    "id": 1,
    "name": "Caesar Salad",
    "description": "Fresh romaine lettuce with parmesan and croutons",
    "price": 8.99,
    "category": "Appetizer",
    "available": true
  },
  {
    "id": 2,
    "name": "Mozzarella Sticks",
    "description": "Crispy fried mozzarella with marinara sauce",
    "price": 7.99,
    "category": "Appetizer",
    "available": true
  }
  // ... (7 more items)
]
```

---

### 2. Get Menu Item by ID
**Endpoint**: `GET /api/menu/{id}`  
**Description**: Retrieves a specific menu item by its ID

**Request**:
```http
GET http://localhost:8080/api/menu/1
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "id": 1,
  "name": "Caesar Salad",
  "description": "Fresh romaine lettuce with parmesan and croutons",
  "price": 8.99,
  "category": "Appetizer",
  "available": true
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `GET /api/menu/999`

---

### 3. Get Menu Items by Category
**Endpoint**: `GET /api/menu/category/{category}`  
**Description**: Retrieves all menu items in a specific category

**Request**:
```http
GET http://localhost:8080/api/menu/category/Appetizer
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns all appetizers
```json
[
  {
    "id": 1,
    "name": "Caesar Salad",
    "description": "Fresh romaine lettuce with parmesan and croutons",
    "price": 8.99,
    "category": "Appetizer",
    "available": true
  },
  {
    "id": 2,
    "name": "Mozzarella Sticks",
    "description": "Crispy fried mozzarella with marinara sauce",
    "price": 7.99,
    "category": "Appetizer",
    "available": true
  }
]
```

**Additional Test Cases**:
- `/category/Main Course` → Should return 3 main courses
- `/category/Dessert` → Should return 2 desserts
- `/category/Beverage` → Should return 2 beverages

---

### 4. Get Available Menu Items
**Endpoint**: `GET /api/menu/available?available={true/false}`  
**Description**: Filters menu items by availability status

**Request**:
```http
GET http://localhost:8080/api/menu/available?available=true
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns all available items

**Additional Test Cases**:
- `?available=false` → Returns unavailable items (Beef Steak, Iced Coffee)
- `?available=true` → Returns 7 available items

---

### 5. Search Menu Items by Name
**Endpoint**: `GET /api/menu/search?name={name}`  
**Description**: Searches menu items by name (partial match, case-insensitive)

**Request**:
```http
GET http://localhost:8080/api/menu/search?name=salad
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
[
  {
    "id": 1,
    "name": "Caesar Salad",
    "description": "Fresh romaine lettuce with parmesan and croutons",
    "price": 8.99,
    "category": "Appetizer",
    "available": true
  }
]
```

**Additional Test Cases**:
- `?name=cake` → Returns "Chocolate Lava Cake"
- `?name=coffee` → Returns "Iced Coffee"
- `?name=xyz` → Returns empty array

---

### 6. Add New Menu Item
**Endpoint**: `POST /api/menu`  
**Description**: Adds a new item to the menu

**Request**:
```http
POST http://localhost:8080/api/menu
Content-Type: application/json

{
  "name": "French Fries",
  "description": "Crispy golden french fries",
  "price": 4.99,
  "category": "Appetizer",
  "available": true
}
```

**Expected Response**:
- **Status Code**: `201 Created`
- **Response Body**:
```json
{
  "id": 10,
  "name": "French Fries",
  "description": "Crispy golden french fries",
  "price": 4.99,
  "category": "Appetizer",
  "available": true
}
```

---

### 7. Toggle Item Availability
**Endpoint**: `PUT /api/menu/{id}/availability`  
**Description**: Toggles the availability status of a menu item

**Request**:
```http
PUT http://localhost:8080/api/menu/4/availability
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**: Returns item with flipped availability
```json
{
  "id": 4,
  "name": "Beef Steak",
  "description": "8oz ribeye steak with garlic butter",
  "price": 28.99,
  "category": "Main Course",
  "available": true
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `PUT /api/menu/999/availability`

---

### 8. Delete Menu Item
**Endpoint**: `DELETE /api/menu/{id}`  
**Description**: Removes a menu item

**Request**:
```http
DELETE http://localhost:8080/api/menu/1
```

**Expected Response** (Success):
- **Status Code**: `204 No Content`

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `DELETE /api/menu/999`

---

## Testing Instructions

### Using cURL

#### Test 1: Get All Menu Items
```bash
curl -X GET http://localhost:8080/api/menu
```

#### Test 2: Get Menu Item by ID
```bash
curl -X GET http://localhost:8080/api/menu/1
```

#### Test 3: Get Items by Category
```bash
curl -X GET http://localhost:8080/api/menu/category/Appetizer
```

#### Test 4: Get Available Items
```bash
curl -X GET "http://localhost:8080/api/menu/available?available=true"
```

#### Test 5: Search by Name
```bash
curl -X GET "http://localhost:8080/api/menu/search?name=salad"
```

#### Test 6: Add New Menu Item
```bash
curl -X POST http://localhost:8080/api/menu \
  -H "Content-Type: application/json" \
  -d '{"name":"French Fries","description":"Crispy golden french fries","price":4.99,"category":"Appetizer","available":true}'
```

#### Test 7: Toggle Availability
```bash
curl -X PUT http://localhost:8080/api/menu/4/availability
```

#### Test 8: Delete Menu Item
```bash
curl -X DELETE http://localhost:8080/api/menu/1
```

### Using Postman

1. **Import Collection**: Create a new collection named "Restaurant Menu API"
2. **Add Base URL**: Set variable `{{baseUrl}}` to `http://localhost:8080`
3. **Add Requests**: Create requests for each endpoint
4. **Test Scenarios**: Test CRUD operations and filtering

### Using Browser (GET requests only)

- Get All Menu Items: `http://localhost:8080/api/menu`
- Get by Category: `http://localhost:8080/api/menu/category/Appetizer`
- Search by Name: `http://localhost:8080/api/menu/search?name=salad`
- Get Available Items: `http://localhost:8080/api/menu/available?available=true`

---

## Expected Test Results

| Test Case | Expected Result |
|-----------|----------------|
| Get all menu items | Returns 9 items initially |
| Get item ID 1 | Returns "Caesar Salad" |
| Get item ID 999 | Returns 404 Not Found |
| Get Appetizer category | Returns 2 items |
| Get available items | Returns 7 items |
| Get unavailable items | Returns 2 items (Beef Steak, Iced Coffee) |
| Search "salad" | Returns "Caesar Salad" |
| Add new item | Returns 201 with ID 10 |
| Toggle availability (ID 4) | Flips available status |
| Delete item ID 1 | Returns 204 No Content |

---

## Notes
- This API uses in-memory storage, so data resets on server restart
- IDs are auto-incremented starting from 1
- Category and name searches are case-insensitive
- Toggle availability switches between true/false
- Some items are initialized as unavailable (Beef Steak, Iced Coffee)
