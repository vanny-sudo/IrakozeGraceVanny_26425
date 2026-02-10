# Library API - Test Documentation

## API Information
**Controller**: `BookController.java`  
**Base URL**: `/api/books`  
**Description**: REST Controller for Library Book Management

---

## Sample Data
The API is initialized with 3 sample books:
1. **Clean Code** by Robert Martin (ISBN: 978-0132350884, Year: 2008)
2. **Effective Java** by Joshua Bloch (ISBN: 978-0134685991, Year: 2018)
3. **Head First Design Patterns** by Eric Freeman (ISBN: 978-0596007126, Year: 2004)

---

## API Endpoints

### 1. Get All Books
**Endpoint**: `GET /api/books`  
**Description**: Retrieves a list of all books in the library

**Request**:
```http
GET http://localhost:8080/api/books
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert Martin",
    "isbn": "978-0132350884",
    "publishedYear": 2008
  },
  {
    "id": 2,
    "title": "Effective Java",
    "author": "Joshua Bloch",
    "isbn": "978-0134685991",
    "publishedYear": 2018
  },
  {
    "id": 3,
    "title": "Head First Design Patterns",
    "author": "Eric Freeman",
    "isbn": "978-0596007126",
    "publishedYear": 2004
  }
]
```

---

### 2. Get Book by ID
**Endpoint**: `GET /api/books/{id}`  
**Description**: Retrieves a specific book by its ID

**Request**:
```http
GET http://localhost:8080/api/books/1
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert Martin",
  "isbn": "978-0132350884",
  "publishedYear": 2008
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `GET /api/books/999`

---

### 3. Search Books by Title
**Endpoint**: `GET /api/books/search?title={title}`  
**Description**: Searches for books by title (partial match, case-insensitive)

**Request**:
```http
GET http://localhost:8080/api/books/search?title=java
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
[
  {
    "id": 2,
    "title": "Effective Java",
    "author": "Joshua Bloch",
    "isbn": "978-0134685991",
    "publishedYear": 2018
  }
]
```

**Additional Test Cases**:
- `?title=design` → Should return "Head First Design Patterns"
- `?title=code` → Should return "Clean Code"
- `?title=xyz` → Should return empty array `[]`

---

### 4. Add New Book
**Endpoint**: `POST /api/books`  
**Description**: Adds a new book to the library

**Request**:
```http
POST http://localhost:8080/api/books
Content-Type: application/json

{
  "title": "Spring Boot in Action",
  "author": "Craig Walls",
  "isbn": "978-1617292545",
  "publishedYear": 2016
}
```

**Expected Response**:
- **Status Code**: `201 Created`
- **Response Body**:
```json
{
  "id": 4,
  "title": "Spring Boot in Action",
  "author": "Craig Walls",
  "isbn": "978-1617292545",
  "publishedYear": 2016
}
```

**Note**: The `id` is auto-generated and assigned by the server.

---

### 5. Delete Book
**Endpoint**: `DELETE /api/books/{id}`  
**Description**: Deletes a book from the library by ID

**Request**:
```http
DELETE http://localhost:8080/api/books/1
```

**Expected Response** (Success):
- **Status Code**: `204 No Content`
- **Response Body**: Empty

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `DELETE /api/books/999`

---

## Testing Instructions

### Using cURL

#### Test 1: Get All Books
```bash
curl -X GET http://localhost:8080/api/books
```

#### Test 2: Get Book by ID
```bash
curl -X GET http://localhost:8080/api/books/1
```

#### Test 3: Search Books
```bash
curl -X GET "http://localhost:8080/api/books/search?title=java"
```

#### Test 4: Add New Book
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Spring Boot in Action","author":"Craig Walls","isbn":"978-1617292545","publishedYear":2016}'
```

#### Test 5: Delete Book
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

### Using Postman

1. **Import Collection**: Create a new collection named "Library API"
2. **Add Base URL**: Set variable `{{baseUrl}}` to `http://localhost:8080`
3. **Add Requests**: Create requests for each endpoint listed above
4. **Test Scenarios**: Run the requests in order to test CRUD operations

### Using Browser (GET requests only)

- Get All Books: `http://localhost:8080/api/books`
- Get Book by ID: `http://localhost:8080/api/books/1`
- Search Books: `http://localhost:8080/api/books/search?title=java`

---

## Expected Test Results

| Test Case | Expected Result |
|-----------|----------------|
| Get all books | Returns 3 books initially |
| Get book ID 1 | Returns "Clean Code" |
| Get book ID 999 | Returns 404 Not Found |
| Search "java" | Returns "Effective Java" |
| Search "xyz" | Returns empty array |
| Add new book | Returns 201 with new book ID 4 |
| Delete book ID 1 | Returns 204 No Content |
| Delete book ID 999 | Returns 404 Not Found |

---

## Notes
- This API uses in-memory storage, so data resets on server restart
- IDs are auto-incremented starting from 1
- Search is case-insensitive and supports partial matches
- All successful GET requests return 200 OK
- Successful POST returns 201 Created
- Successful DELETE returns 204 No Content
