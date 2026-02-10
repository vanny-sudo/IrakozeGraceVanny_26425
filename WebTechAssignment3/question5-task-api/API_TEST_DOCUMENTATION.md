# Task Management API - Test Documentation

## API Information
**Controller**: `TaskController.java`  
**Base URL**: `/api/tasks`  
**Description**: REST Controller for Task Management

---

## Sample Data
The API is initialized with 6 sample tasks:
1. **Complete Spring Boot Assignment** - HIGH priority, not completed
2. **Study for Database Exam** - HIGH priority, not completed
3. **Buy Groceries** - MEDIUM priority, not completed
4. **Gym Workout** - MEDIUM priority, completed
5. **Read Book Chapter** - LOW priority, not completed
6. **Team Meeting Notes** - LOW priority, completed

---

## API Endpoints

### 1. Get All Tasks
**Endpoint**: `GET /api/tasks`  
**Description**: Retrieves a list of all tasks

**Request**:
```http
GET http://localhost:8080/api/tasks
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**:
```json
[
  {
    "taskId": 1,
    "title": "Complete Spring Boot Assignment",
    "description": "Finish all 5 questions and bonus",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  },
  {
    "taskId": 2,
    "title": "Study for Database Exam",
    "description": "Review normalization and SQL joins",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-20"
  }
  // ... (4 more tasks)
]
```

---

### 2. Get Task by ID
**Endpoint**: `GET /api/tasks/{taskId}`  
**Description**: Retrieves a specific task by its ID

**Request**:
```http
GET http://localhost:8080/api/tasks/1
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "taskId": 1,
  "title": "Complete Spring Boot Assignment",
  "description": "Finish all 5 questions and bonus",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-15"
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `GET /api/tasks/999`

---

### 3. Get Tasks by Status
**Endpoint**: `GET /api/tasks/status?completed={true/false}`  
**Description**: Filters tasks by completion status

**Request** (Get incomplete tasks):
```http
GET http://localhost:8080/api/tasks/status?completed=false
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns 4 incomplete tasks
```json
[
  {
    "taskId": 1,
    "title": "Complete Spring Boot Assignment",
    "description": "Finish all 5 questions and bonus",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  }
  // ... (3 more incomplete tasks)
]
```

**Additional Test Cases**:
- `?completed=true` → Returns 2 completed tasks
- `?completed=false` → Returns 4 incomplete tasks

---

### 4. Get Tasks by Priority
**Endpoint**: `GET /api/tasks/priority/{priority}`  
**Description**: Retrieves all tasks with a specific priority level

**Request**:
```http
GET http://localhost:8080/api/tasks/priority/HIGH
```

**Expected Response**:
- **Status Code**: `200 OK`
- **Response Body**: Returns 2 high-priority tasks
```json
[
  {
    "taskId": 1,
    "title": "Complete Spring Boot Assignment",
    "description": "Finish all 5 questions and bonus",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  },
  {
    "taskId": 2,
    "title": "Study for Database Exam",
    "description": "Review normalization and SQL joins",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-20"
  }
]
```

**Additional Test Cases**:
- `/priority/MEDIUM` → Returns 2 medium-priority tasks
- `/priority/LOW` → Returns 2 low-priority tasks
- `/priority/URGENT` → Returns empty array

---

### 5. Create New Task
**Endpoint**: `POST /api/tasks`  
**Description**: Creates a new task

**Request**:
```http
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Write Documentation",
  "description": "Document all API endpoints",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-12"
}
```

**Expected Response**:
- **Status Code**: `201 Created`
- **Response Body**:
```json
{
  "taskId": 7,
  "title": "Write Documentation",
  "description": "Document all API endpoints",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-12"
}
```

---

### 6. Update Task
**Endpoint**: `PUT /api/tasks/{taskId}`  
**Description**: Updates all information for an existing task

**Request**:
```http
PUT http://localhost:8080/api/tasks/1
Content-Type: application/json

{
  "title": "Complete Spring Boot Assignment - Updated",
  "description": "Finish all 6 questions including bonus",
  "completed": false,
  "priority": "MEDIUM",
  "dueDate": "2026-02-16"
}
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "taskId": 1,
  "title": "Complete Spring Boot Assignment - Updated",
  "description": "Finish all 6 questions including bonus",
  "completed": false,
  "priority": "MEDIUM",
  "dueDate": "2026-02-16"
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `PUT /api/tasks/999`

---

### 7. Mark Task as Completed
**Endpoint**: `PATCH /api/tasks/{taskId}/complete`  
**Description**: Marks a specific task as completed

**Request**:
```http
PATCH http://localhost:8080/api/tasks/1/complete
```

**Expected Response** (Success):
- **Status Code**: `200 OK`
- **Response Body**:
```json
{
  "taskId": 1,
  "title": "Complete Spring Boot Assignment",
  "description": "Finish all 5 questions and bonus",
  "completed": true,
  "priority": "HIGH",
  "dueDate": "2026-02-15"
}
```

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `PATCH /api/tasks/999/complete`

---

### 8. Delete Task
**Endpoint**: `DELETE /api/tasks/{taskId}`  
**Description**: Deletes a task from the system

**Request**:
```http
DELETE http://localhost:8080/api/tasks/1
```

**Expected Response** (Success):
- **Status Code**: `204 No Content`

**Expected Response** (Not Found):
- **Status Code**: `404 Not Found`
- **Request Example**: `DELETE /api/tasks/999`

---

## Testing Instructions

### Using cURL

#### Test 1: Get All Tasks
```bash
curl -X GET http://localhost:8080/api/tasks
```

#### Test 2: Get Task by ID
```bash
curl -X GET http://localhost:8080/api/tasks/1
```

#### Test 3: Get Tasks by Status
```bash
curl -X GET "http://localhost:8080/api/tasks/status?completed=false"
```

#### Test 4: Get Tasks by Priority
```bash
curl -X GET http://localhost:8080/api/tasks/priority/HIGH
```

#### Test 5: Create New Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Write Documentation","description":"Document all API endpoints","completed":false,"priority":"HIGH","dueDate":"2026-02-12"}'
```

#### Test 6: Update Task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Complete Spring Boot Assignment - Updated","description":"Finish all 6 questions including bonus","completed":false,"priority":"MEDIUM","dueDate":"2026-02-16"}'
```

#### Test 7: Mark Task as Completed
```bash
curl -X PATCH http://localhost:8080/api/tasks/1/complete
```

#### Test 8: Delete Task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

### Using Postman

1. **Import Collection**: Create a new collection named "Task Management API"
2. **Add Base URL**: Set variable `{{baseUrl}}` to `http://localhost:8080`
3. **Add Requests**: Create requests for each endpoint
4. **Test Scenarios**: Test CRUD operations and filtering

### Using Browser (GET requests only)

- Get All Tasks: `http://localhost:8080/api/tasks`
- Get Task by ID: `http://localhost:8080/api/tasks/1`
- Get by Status: `http://localhost:8080/api/tasks/status?completed=false`
- Get by Priority: `http://localhost:8080/api/tasks/priority/HIGH`

---

## Expected Test Results

| Test Case | Expected Result |
|-----------|----------------|
| Get all tasks | Returns 6 tasks initially |
| Get task ID 1 | Returns "Complete Spring Boot Assignment" |
| Get task ID 999 | Returns 404 Not Found |
| Get completed tasks | Returns 2 completed tasks |
| Get incomplete tasks | Returns 4 incomplete tasks |
| Get HIGH priority | Returns 2 tasks |
| Get MEDIUM priority | Returns 2 tasks |
| Get LOW priority | Returns 2 tasks |
| Create new task | Returns 201 with task ID 7 |
| Update task ID 1 | Returns 200 with updated data |
| Mark task as completed | Sets completed = true |
| Delete task ID 1 | Returns 204 No Content |

---

## Notes
- This API uses in-memory storage, so data resets on server restart
- Task IDs are auto-incremented starting from 1
- Priority values are: LOW, MEDIUM, HIGH (case-insensitive)
- Date format: YYYY-MM-DD
- PATCH endpoint only updates the completed status
- PUT endpoint updates all task fields
- Initially 2 tasks are completed (IDs 4 and 6)
