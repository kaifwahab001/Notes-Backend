# 📘 Notes App – Backend API Documentation

## 🌍 Base URL

```
http://localhost:8080/api
```

---

# 🔐 Authentication APIs

## 1️⃣ Register User

### Endpoint
```
POST /auth/register
```

### Request Body
```json
{
  "name": "Kaif",
  "email": "kaif@gmail.com",
  "password": "123456"
}
```

### Success Response (201)
```json
{
  "status": 201,
  "error": null,
  "message": "User Registered Successfully",
  "path": "/api/auth/register",
  "data": null,
  "timestamp": "2026-02-23T10:21:32"
}
```

---

## 2️⃣ Login User

### Endpoint
```
POST /auth/login
```

### Request Body
```json
{
  "email": "kaif@gmail.com",
  "password": "123456"
}
```

### Success Response (200)
```json
{
  "status": 200,
  "error": null,
  "message": "Login successful",
  "path": "/api/auth/login",
  "data": "JWT_TOKEN_HERE",
  "timestamp": "2026-02-23T10:22:10"
}
```

⚠️ Save the `data` field as JWT token in localStorage.

---

# 🔒 Protected Routes

All routes below require:

```
Authorization: Bearer JWT_TOKEN
```

---

# 📝 Notes APIs

## 3️⃣ Get All Notes

```
GET /notes
```

### Response
```json
{
  "status": 200,
  "error": null,
  "message": "Notes fetched successfully",
  "path": "/api/notes",
  "data": [
    {
      "id": 1,
      "title": "Shopping List",
      "content": "Milk, Eggs",
      "color": "#ffffff",
      "pinned": false,
      "archived": false,
      "trashed": false,
      "createdAt": "2026-02-23T09:30:00",
      "updatedAt": "2026-02-23T09:30:00"
    }
  ],
  "timestamp": "2026-02-23T10:25:00"
}
```

---

## 4️⃣ Create Note

```
POST /notes
```

### Request Body
```json
{
  "title": "Meeting Notes",
  "content": "Discuss project",
  "color": "#ffffff",
  "pinned": false,
  "archived": false,
  "trashed": false
}
```

---

## 5️⃣ Update Note

```
PUT /notes/{id}
```

---

## 6️⃣ Move Note to Trash (Soft Delete)

```
PATCH /notes/{id}/trash
```

---

## 7️⃣ Restore Note

```
PATCH /notes/{id}/restore
```

---

## 8️⃣ Permanent Delete

```
DELETE /notes/{id}
```

---

## 9️⃣ Pin / Unpin

```
PATCH /notes/{id}/pin
```

---

## 🔟 Archive / Unarchive

```
PATCH /notes/{id}/archive
```

---

## 1️⃣1️⃣ Search Notes

```
GET /notes/search?keyword=meeting
```

---

## 1️⃣2️⃣ Get Archived Notes

```
GET /notes/archived
```

---

## 1️⃣3️⃣ Get Trashed Notes

```
GET /notes/trashed
```

---

# ⚠️ Error Response Format

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Email already exists",
  "path": "/api/auth/register",
  "data": null,
  "timestamp": "2026-02-23T10:30:00"
}
```

---

# 📋 API Summary

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /auth/register | Register user |
| POST | /auth/login | Login user |
| GET | /notes | Get user notes |
| POST | /notes | Create note |
| PUT | /notes/{id} | Update note |
| PATCH | /notes/{id}/pin | Pin/Unpin |
| PATCH | /notes/{id}/archive | Archive |
| PATCH | /notes/{id}/trash | Move to trash |
| PATCH | /notes/{id}/restore | Restore |
| DELETE | /notes/{id} | Permanent delete |
| GET | /notes/search | Search |
| GET | /notes/archived | Archived |
| GET | /notes/trashed | Trashed |

---

# 🧠 Architecture Notes

- JWT-based authentication
- Soft delete strategy
- Structured ApiResponse
- Global exception handling
- Spring Security + JwtFilter
- Clean layered architecture

