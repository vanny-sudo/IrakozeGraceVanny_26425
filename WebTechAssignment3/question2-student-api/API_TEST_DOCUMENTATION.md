# Student API - Test Documentation

## API Information
**Controller**: `StudentController.java`  
**Base URL**: `/api/students`  
**Description**: REST Controller for Student Registration Management

---

## Sample Data
The API is initialized with 5 sample students:
1. **John Doe** - Computer Science, GPA: 3.8
2. **Jane Smith** - Computer Science, GPA: 3.9
3. **Mike Johnson** - Business Administration, GPA: 3.2
4. **Sarah Williams** - Engineering, GPA: 3.6
5. **David Brown** - Computer Science, GPA: 3.4

---

## API Endpoints

### 1. Get All Students
**Endpoint**: `GET /api/students`  
**Description**: Retrieves a list of all registered students

**Request**:
```http
GET http://localhost:8080/api/students
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "major": "Computer Science",
    "gpa": 3.8
  },
  {
    "studentId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "major": "Computer Science",
    "gpa": 3.9
  }
  // ... (3 more students)
]
```

---

### 2. Get Student by ID
**Endpoint**: `GET /api/students/{studentId}`  
**Description**: Retrieves a specific student by their ID

**Request**:
```http
GET http://localhost:8080/api/students/1
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "studentId": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "major": "Computer Science",
  "gpa": 3.8
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `GET /api/students/999`

---

### 3. Get Students by Major
**Endpoint**: `GET /api/students/major/{major}`  
**Description**: Retrieves all students enrolled in a specific major

**Request**:
```http
GET http://localhost:8080/api/students/major/Computer Science
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "major": "Computer Science",
    "gpa": 3.8
  },
  {
    "studentId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "major": "Computer Science",
    "gpa": 3.9
  },
  {
    "studentId": 5,
    "firstName": "David",
    "lastName": "Brown",
    "email": "david.b@example.com",
    "major": "Computer Science",
    "gpa": 3.4
  }
]
```

**Additional Test Cases**:
- `/major/Engineering` → Should return Sarah Williams
- `/major/Business Administration` → Should return Mike Johnson
- `/major/Mathematics` → Should return empty array

---

### 4. Filter Students by GPA
**Endpoint**: `GET /api/students/filter?gpa={minGpa}`  
**Description**: Filters students with GPA greater than or equal to the minimum threshold

**Request**:
```http
GET http://localhost:8080/api/students/filter?gpa=3.5
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns students with GPA >= 3.5
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "major": "Computer Science",
    "gpa": 3.8
  },
  {
    "studentId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "major": "Computer Science",
    "gpa": 3.9
  },
  {
    "studentId": 4,
    "firstName": "Sarah",
    "lastName": "Williams",
    "email": "sarah.w@example.com",
    "major": "Engineering",
    "gpa": 3.6
  }
]
```

**Additional Test Cases**:
- `?gpa=4.0` → Should return empty array (no students with 4.0)
- `?gpa=3.0` → Should return all 5 students

---

### 5. Register New Student
**Endpoint**: `POST /api/students`  
**Description**: Registers a new student in the system

**Request**:
```http
POST http://localhost:8080/api/students
Content-Type: application/json

{
  "firstName": "Alice",
  "lastName": "Cooper",
  "email": "alice.cooper@example.com",
  "major": "Computer Science",
  "gpa": 3.7
}
```

**Expected Response**:
- **Status Code**: `201 Created`
- **Response Body**:
```json
{
  "studentId": 6,
  "firstName": "Alice",
  "lastName": "Cooper",
  "email": "alice.cooper@example.com",
  "major": "Computer Science",
  "gpa": 3.7
}
```

---

### 6. Update Student Information
**Endpoint**: `PUT /api/students/{studentId}`  
**Description**: Updates all information for an existing student

**Request**:
```http
PUT http://localhost:8080/api/students/1
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe.updated@example.com",
  "major": "Software Engineering",
  "gpa": 3.9
}
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "studentId": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe.updated@example.com",
  "major": "Software Engineering",
  "gpa": 3.9
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `PUT /api/students/999`

---

## Testing Instructions

### Using cURL

#### Test 1: Get All Students
```bash
curl -X GET http://localhost:8080/api/students
```

#### Test 2: Get Student by ID
```bash
curl -X GET http://localhost:8080/api/students/1
```

#### Test 3: Get Students by Major
```bash
curl -X GET "http://localhost:8080/api/students/major/Computer Science"
```

#### Test 4: Filter by GPA
```bash
curl -X GET "http://localhost:8080/api/students/filter?gpa=3.5"
```

#### Test 5: Register New Student
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Alice","lastName":"Cooper","email":"alice.cooper@example.com","major":"Computer Science","gpa":3.7}'
```

#### Test 6: Update Student
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","email":"john.doe.updated@example.com","major":"Software Engineering","gpa":3.9}'
```

### Using Postman

1. **Import Collection**: Create a new collection named "Student API"
2. **Add Base URL**: Set variable `{{baseUrl}}` to `http://localhost:8080`
3. **Add Requests**: Create requests for each endpoint
4. **Test Scenarios**: Test registration, retrieval, filtering, and updates

### Using Browser (GET requests only)

- Get All Students: `http://localhost:8080/api/students`
- Get Student by ID: `http://localhost:8080/api/students/1`
- Filter by GPA: `http://localhost:8080/api/students/filter?gpa=3.5`
- Get by Major: `http://localhost:8080/api/students/major/Computer Science`

---

## Expected Test Results

| Test Case | Expected Result |
|-----------|----------------|
| Get all students | Returns 5 students initially |
| Get student ID 1 | Returns John Doe |
| Get student ID 999 | Returns 404 Not Found |
| Get CS major students | Returns 3 students |
| Filter GPA >= 3.5 | Returns 3 students |
| Filter GPA >= 4.0 | Returns empty array |
| Register new student | Returns 201 with student ID 6 |
| Update student ID 1 | Returns 200 with updated data |
| Update student ID 999 | Returns 404 Not Found |

---

## Notes
- This API uses in-memory storage, so data resets on server restart
- Student IDs are auto-incremented starting from 1
- Major comparison is case-insensitive
- GPA filter uses greater-than-or-equal-to comparison
- PUT operation updates all fields of the student
