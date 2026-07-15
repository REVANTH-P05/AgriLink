# 🌱 AgriLink — Smart Agriculture Marketplace Platform

AgriLink is a modern full-stack agriculture platform designed to connect farmers and customers through a digital marketplace. The application enables farmers to showcase their agricultural products, manage listings, and interact directly with customers without depending on traditional intermediaries.

Built with modern web technologies, AgriLink provides a simple, scalable, and user-friendly solution for improving agricultural product accessibility and digital farming experiences.

---

## ✨ Features

## 1. 🔐 Secure Authentication & User Management

- User registration and login system.
- Secure authentication for farmers and customers.
- Role-based access control for different user types.
- Protected routes to ensure authorized access.
- User profile management.

---

## 2. 🌾 Farmer Product Management (CRUD)

Complete agricultural product management system:

- Add new farming products.
- Upload product information.
- Update existing product details.
- Delete unavailable products.
- Manage product availability.
- View personal product listings.

Supports complete CRUD operations:

- **Create** → Add agricultural products.
- **Read** → View product details.
- **Update** → Modify product information.
- **Delete** → Remove products.

---

## 3. 🛒 Digital Agricultural Marketplace

A platform where customers can discover agricultural products.

Features:

- Browse available products.
- Search products easily.
- View product details.
- Check farmer information.
- Explore different categories of agricultural products.
- Direct connection between farmers and customers.

---

## 4. 👨‍🌾 Farmer Dashboard

A dedicated dashboard for farmers to manage their agricultural activities.

Includes:

- Product overview.
- Listed products management.
- Product status tracking.
- Farmer profile management.
- Easy access to marketplace features.

---

## 5. 👥 Customer Module

Customer-focused features:

- Create customer accounts.
- Explore farming products.
- View product details.
- Connect with farmers.
- Manage purchasing interests.

---

## 6. 📊 Product Search & Filtering

Efficient product discovery system:

- Search products by name.
- Filter products based on categories.
- Quick access to available products.
- Improved user experience.

---

## 7. 📱 Responsive User Interface

Modern responsive design:

- Mobile-friendly layouts.
- Clean navigation.
- User-friendly components.
- Optimized experience across devices.

---

# 🏗️ Application Architecture

```
                 Users
                   |
        ------------------------
        |                      |
     Farmer                Customer
        |                      |
        -------- Frontend -------
                   |
              Backend API
                   |
              Database
```

---

# 🛠️ Tech Stack

## Frontend

- HTML5
- CSS3
- JavaScript
- Responsive UI Components


## Backend

- Java


## Database

- PostgreSQL
- Supabase




## Development Tools

- Git
- GitHub
- VS Code



---

# 📂 Project Structure

```
AgriLink
│
├── client
│   ├── src
│   ├── components
│   ├── pages
│   └── assets
│
├── server
│   ├── controllers
│   ├── routes
│   ├── models
│   ├── middleware
│   └── server.js
│
├── package.json
├── README.md
└── .env
```

---

# 🚀 Getting Started

Follow these steps to run AgriLink locally.

---

## 1. Clone Repository

```bash
git clone https://github.com/REVANTH-P05/AgriLink.git
```

Navigate into the project:

```bash
cd AgriLink
```

---

## 2. Install Dependencies

Install backend dependencies:

```bash
npm install
```

Install frontend dependencies:

```bash
cd client
npm install
```

---

## 3. Configure Environment Variables

Create a `.env` file in the backend directory.

Example:

```
PORT=5000

MONGO_URI=your_mongodb_connection_string

JWT_SECRET=your_secret_key
```

---

## 4. Run Application

Start backend server:

```bash
npm start
```

Start frontend:

```bash
npm run dev
```

The application will run locally.

---

# 🌐 Deployment

AgriLink is deployed using Railway cloud infrastructure.

Live Application:

https://agrilink-production-a31a.up.railway.app/

---



