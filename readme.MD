# 🎓 KIM Online Course API

A robust and scalable RESTful API for the **KIM Online Course Platform**, built with **Node.js**, **Express.js**, and **MongoDB**. This backend provides secure authentication, course management, lesson management, enrollments, and user administration for modern e-learning applications.

---

## 🚀 Overview

The **KIM Online Course API** serves as the backend engine for an online learning platform. It exposes RESTful endpoints that allow frontend applications (Web, Mobile, or Desktop) to perform operations such as:

- User Registration & Authentication
- Course Management
- Lesson & Module Management
- Student Enrollment
- Learning Progress Tracking
- Role-Based Authorization
- User Profile Management

---

## ✨ Features

- 🔐 JWT Authentication
- 👤 User Registration & Login
- 🎓 Course CRUD Operations
- 📚 Lesson & Module Management
- 📝 Student Enrollment
- 📊 Learning Progress Tracking
- 👨‍🏫 Instructor & Admin Roles
- 🔍 Search & Filter Courses
- 📁 RESTful API Design
- 🌐 MongoDB Database Integration
- ⚡ Error Handling & Validation

---

# 🛠 Technology Stack

| Technology | Description |
|------------|-------------|
| Node.js | JavaScript Runtime |
| Express.js | REST API Framework |
| MongoDB | NoSQL Database |
| Mongoose | MongoDB ODM |
| JWT | Authentication |
| bcrypt.js | Password Encryption |
| dotenv | Environment Variables |
| CORS | Cross-Origin Resource Sharing |
| Nodemon | Development Server |

---

# 📁 Project Structure

```text
kim-online-course-api/
│
├── src/
│   ├── config/
│   ├── controllers/
│   ├── middleware/
│   ├── models/
│   ├── routes/
│   ├── services/
│   ├── utils/
│   ├── validations/
│   └── app.js
│
├── uploads/
├── .env.example
├── package.json
├── server.js
└── README.md
```

---

# ⚙ Installation

## Clone the Repository

```bash
git clone https://github.com/SILAMEAS/kim-online-course-api.git
```

Navigate to the project

```bash
cd kim-online-course-api
```

Install dependencies

```bash
npm install
```

---

# 🔑 Environment Variables

Create a `.env` file in the project root.

```env
PORT=3000

MONGODB_URI=mongodb://localhost:27017/kim-online-course

JWT_SECRET=your_secret_key

JWT_EXPIRE=7d
```

---

# ▶ Running the Project

Development

```bash
npm run dev
```

Production

```bash
npm start
```

The API will be available at

```
http://localhost:3000
```

---

# 📖 API Documentation

## Authentication

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /api/auth/register | Register User |
| POST | /api/auth/login | Login |
| GET | /api/auth/profile | Current User |

---

## Users

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/users | Get All Users |
| GET | /api/users/:id | Get User |
| PUT | /api/users/:id | Update User |
| DELETE | /api/users/:id | Delete User |

---

## Courses

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/courses | Get All Courses |
| GET | /api/courses/:id | Get Course |
| POST | /api/courses | Create Course |
| PUT | /api/courses/:id | Update Course |
| DELETE | /api/courses/:id | Delete Course |

---

## Lessons

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/courses/:courseId/lessons | Get Lessons |
| POST | /api/courses/:courseId/lessons | Create Lesson |
| PUT | /api/lessons/:id | Update Lesson |
| DELETE | /api/lessons/:id | Delete Lesson |

---

## Enrollments

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /api/courses/:id/enroll | Enroll Student |
| GET | /api/enrollments | My Enrollments |
| DELETE | /api/enrollments/:id | Cancel Enrollment |

---

# 📦 Example Request

## Register

```http
POST /api/auth/register
```

```json
{
  "name": "Kim Sour",
  "email": "kim@gmail.com",
  "password": "12345678"
}
```

Response

```json
{
  "success": true,
  "message": "User registered successfully"
}
```

---

## Login

```http
POST /api/auth/login
```

```json
{
  "email": "kim@gmail.com",
  "password": "12345678"
}
```

Response

```json
{
  "token": "eyJhbGciOiJIUzI1NiIs..."
}
```

---

## Create Course

```http
POST /api/courses
```

```json
{
  "title": "Node.js Masterclass",
  "description": "Complete backend development course.",
  "category": "Programming",
  "price": 49.99
}
```

Response

```json
{
  "_id": "6876fd34...",
  "title": "Node.js Masterclass",
  "description": "Complete backend development course.",
  "category": "Programming",
  "price": 49.99,
  "createdAt": "2026-01-20T10:00:00Z"
}
```

---

# 🧪 Testing

Run tests

```bash
npm test
```

---

# 🚀 Deployment

This API can be deployed to:

- Render
- Railway
- Heroku
- DigitalOcean
- AWS
- Azure
- Google Cloud
- Docker

Production checklist:

- Configure environment variables
- Enable HTTPS
- Connect MongoDB Atlas
- Configure CORS
- Use PM2 or Docker
- Enable Logging & Monitoring

---

# 🔒 Authentication

The API uses **JWT (JSON Web Token)**.

Example Authorization Header

```http
Authorization: Bearer YOUR_ACCESS_TOKEN
```

---

# 📌 Roadmap

- Email Verification
- Forgot Password
- Refresh Token
- File Upload
- Video Streaming
- Payment Integration
- Course Reviews
- Notifications
- Swagger Documentation
- Admin Dashboard

---

# 👨‍💻 Author

**Kim Sour**

💼 Full-Stack Web Developer

🌐 Portfolio: https://moeurk-kimsour.vercel.app/

🐙 GitHub: https://github.com/moeurkkimsour

💼 LinkedIn: https://www.linkedin.com/in/moeurk-kimsour-4553803bb

📧 Email: moeurkkimsour@gmail.com

---

# 📄 License

This project is licensed under the MIT License.

---

⭐ If you found this project helpful, please consider giving it a **Star** on GitHub!
