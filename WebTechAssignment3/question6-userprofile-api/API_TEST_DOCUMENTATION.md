# User Profile API - Test Documentation

## API Information
**Controller**: `UserProfileController.java`  
**Base URL**: `/api/users`  
**Description**: REST Controller for User Profile Management  
**Special Feature**: All responses are wrapped in a standardized `ApiResponse` format

---

## API Response Format

All endpoints return responses wrapped in the following format:

**Success Response**:
```json
{
  "success": true,
  "message": "Operation successful message",
  "data": { /* actual data */ }
}
```

**Error Response**:
```json
{
  "success": false,
  "message": "Error description",
  "data": null
}
```

---

## Sample Data
The API is initialized with 5 sample user profiles:
1. **john_doe** - USA, 28, Active
2. **jane_smith** - UK, 32, Active
3. **mike_wilson** - Canada, 25, Active
4. **sarah_jones** - USA, 45, Inactive
5. **david_brown** - Australia, 35, Active

---

## API Endpoints

### 1. Get All Users
**Endpoint**: `GET /api/users`  
**Description**: Retrieves all user profiles

**Request**:
```http
GET http://localhost:8080/api/users
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "User profiles retrieved successfully",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer passionate about coding",
      "active": true
    }
    // ... (4 more users)
  ]
}
```

---

### 2. Get User by ID
**Endpoint**: `GET /api/users/{userId}`  
**Description**: Retrieves a specific user profile by ID

**Request**:
```http
GET http://localhost:8080/api/users/1
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "User profile found",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software developer passionate about coding",
    "active": true
  }
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Response Body**:
```json
{
  "success": false,
  "message": "User profile not found with ID: 999",
  "data": null
}
```

---

### 3. Search User by Username
**Endpoint**: `GET /api/users/search/username/{username}`  
**Description**: Searches for a user by their username (case-insensitive)

**Request**:
```http
GET http://localhost:8080/api/users/search/username/john_doe
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "User found with username: john_doe",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software developer passionate about coding",
    "active": true
  }
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Response Body**:
```json
{
  "success": false,
  "message": "No user found with username: xyz_user",
  "data": null
}
```

---

### 4. Get Users by Country
**Endpoint**: `GET /api/users/search/country/{country}`  
**Description**: Retrieves all users from a specific country

**Request**:
```http
GET http://localhost:8080/api/users/search/country/USA
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "Found 2 user(s) from USA",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer passionate about coding",
      "active": true
    },
    {
      "userId": 4,
      "username": "sarah_jones",
      "email": "sarah@example.com",
      "fullName": "Sarah Jones",
      "age": 45,
      "country": "USA",
      "bio": "Business consultant",
      "active": false
    }
  ]
}
```

**Additional Test Cases**:
- `/search/country/UK` → Returns 1 user (Jane Smith)
- `/search/country/Canada` → Returns 1 user (Mike Wilson)
- `/search/country/Australia` → Returns 1 user (David Brown)

---

### 5. Search Users by Age Range
**Endpoint**: `GET /api/users/search/age-range?min={min}&max={max}`  
**Description**: Searches for users within a specified age range

**Request**:
```http
GET http://localhost:8080/api/users/search/age-range?min=25&max=30
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "Found 2 user(s) in age range 25-30",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer passionate about coding",
      "active": true
    },
    {
      "userId": 3,
      "username": "mike_wilson",
      "email": "mike@example.com",
      "fullName": "Mike Wilson",
      "age": 25,
      "country": "Canada",
      "bio": "Graphic designer and artist",
      "active": true
    }
  ]
}
```

**Additional Test Cases**:
- `?min=30&max=40` → Returns 2 users
- `?min=18&max=100` → Returns all 5 users

---

### 6. Get Active Users
**Endpoint**: `GET /api/users/active`  
**Description**: Retrieves all active user profiles

**Request**:
```http
GET http://localhost:8080/api/users/active
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "Found 4 active user(s)",
  "data": [
    // ... (4 active users, excluding Sarah Jones)
  ]
}
```

---

### 7. Create User Profile
**Endpoint**: `POST /api/users`  
**Description**: Creates a new user profile

**Request**:
```http
POST http://localhost:8080/api/users
Content-Type: application/json

{
  "username": "alice_wonder",
  "email": "alice@example.com",
  "fullName": "Alice Wonder",
  "age": 27,
  "country": "USA",
  "bio": "Data scientist and AI enthusiast",
  "active": true
}
```

**Expected Response**:
- **Status Code**: `201 Created`
- **Response Body**:
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 6,
    "username": "alice_wonder",
    "email": "alice@example.com",
    "fullName": "Alice Wonder",
    "age": 27,
    "country": "USA",
    "bio": "Data scientist and AI enthusiast",
    "active": true
  }
}
```

---

### 8. Update User Profile
**Endpoint**: `PUT /api/users/{userId}`  
**Description**: Updates all information for an existing user profile

**Request**:
```http
PUT http://localhost:8080/api/users/1
Content-Type: application/json

{
  "username": "john_doe_updated",
  "email": "john.updated@example.com",
  "fullName": "John Doe Updated",
  "age": 29,
  "country": "USA",
  "bio": "Senior software developer",
  "active": true
}
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "User profile updated successfully",
  "data": {
    "userId": 1,
    "username": "john_doe_updated",
    "email": "john.updated@example.com",
    "fullName": "John Doe Updated",
    "age": 29,
    "country": "USA",
    "bio": "Senior software developer",
    "active": true
  }
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Response Body**:
```json
{
  "success": false,
  "message": "Cannot update - User not found with ID: 999",
  "data": null
}
```

---

### 9. Activate User Profile
**Endpoint**: `PATCH /api/users/{userId}/activate`  
**Description**: Activates a user profile (sets active status to true)

**Request**:
```http
PATCH http://localhost:8080/api/users/4/activate
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "User profile activated successfully",
  "data": {
    "userId": 4,
    "username": "sarah_jones",
    "email": "sarah@example.com",
    "fullName": "Sarah Jones",
    "age": 45,
    "country": "USA",
    "bio": "Business consultant",
    "active": true
  }
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Response Body**:
```json
{
  "success": false,
  "message": "Cannot activate - User not found with ID: 999",
  "data": null
}
```

---

### 10. Deactivate User Profile
**Endpoint**: `PATCH /api/users/{userId}/deactivate`  
**Description**: Deactivates a user profile (sets active status to false)

**Request**:
```http
PATCH http://localhost:8080/api/users/1/deactivate
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "User profile deactivated successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software developer passionate about coding",
    "active": false
  }
}
```

---

### 11. Delete User Profile
**Endpoint**: `DELETE /api/users/{userId}`  
**Description**: Deletes a user profile from the system

**Request**:
```http
DELETE http://localhost:8080/api/users/1
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "success": true,
  "message": "User profile deleted successfully",
  "data": null
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Response Body**:
```json
{
  "success": false,
  "message": "Cannot delete - User not found with ID: 999",
  "data": null
}
```

---

## Testing Instructions

### Using cURL

#### Test 1: Get All Users
```bash
curl -X GET http://localhost:8080/api/users
```

#### Test 2: Get User by ID
```bash
curl -X GET http://localhost:8080/api/users/1
```

#### Test 3: Search by Username
```bash
curl -X GET http://localhost:8080/api/users/search/username/john_doe
```

#### Test 4: Get Users by Country
```bash
curl -X GET http://localhost:8080/api/users/search/country/USA
```

#### Test 5: Search by Age Range
```bash
curl -X GET "http://localhost:8080/api/users/search/age-range?min=25&max=30"
```

#### Test 6: Get Active Users
```bash
curl -X GET http://localhost:8080/api/users/active
```

#### Test 7: Create User Profile
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"username":"alice_wonder","email":"alice@example.com","fullName":"Alice Wonder","age":27,"country":"USA","bio":"Data scientist and AI enthusiast","active":true}'
```

#### Test 8: Update User Profile
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"username":"john_doe_updated","email":"john.updated@example.com","fullName":"John Doe Updated","age":29,"country":"USA","bio":"Senior software developer","active":true}'
```

#### Test 9: Activate User
```bash
curl -X PATCH http://localhost:8080/api/users/4/activate
```

#### Test 10: Deactivate User
```bash
curl -X PATCH http://localhost:8080/api/users/1/deactivate
```

#### Test 11: Delete User
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

### Using Postman

1. **Import Collection**: Create a new collection named "User Profile API"
2. **Add Base URL**: Set variable `{{baseUrl}}` to `http://localhost:8080`
3. **Add Requests**: Create requests for each endpoint
4. **Test Scenarios**: Test CRUD operations, searching, and status management

### Using Browser (GET requests only)

- Get All Users: `http://localhost:8080/api/users`
- Get User by ID: `http://localhost:8080/api/users/1`
- Search by Username: `http://localhost:8080/api/users/search/username/john_doe`
- Get by Country: `http://localhost:8080/api/users/search/country/USA`
- Search by Age: `http://localhost:8080/api/users/search/age-range?min=25&max=30`
- Get Active Users: `http://localhost:8080/api/users/active`

---

## Expected Test Results

| Test Case | Expected Result |
|-----------|----------------|
| Get all users | Returns 5 users with success wrapper |
| Get user ID 1 | Returns john_doe with success message |
| Get user ID 999 | Returns 404 with error message |
| Search username "john_doe" | Returns user with success message |
| Search username "xyz_user" | Returns 404 with error message |
| Get users from USA | Returns 2 users |
| Get age range 25-30 | Returns 2 users |
| Get active users | Returns 4 users (excludes Sarah Jones) |
| Create new user | Returns 201 with user ID 6 |
| Update user ID 1 | Returns 200 with updated data |
| Update user ID 999 | Returns 404 with error message |
| Activate user ID 4 | Sets active = true |
| Deactivate user ID 1 | Sets active = false |
| Delete user ID 1 | Returns 200 with success message |
| Delete user ID 999 | Returns 404 with error message |

---

## Notes
- **Unique Feature**: All responses are wrapped in `ApiResponse` with `success`, `message`, and `data` fields
- This API uses in-memory storage, so data resets on server restart
- User IDs are auto-incremented starting from 1
- Username search is case-insensitive
- Initially 4 users are active, 1 is inactive (Sarah Jones)
- DELETE returns 200 OK (not 204) because it includes a response body
- Country comparison is case-insensitive
- Age range uses inclusive comparison (min <= age <= max)
