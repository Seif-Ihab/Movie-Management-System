# 🎬 Movie Management System (Full-Stack)

A comprehensive web application for managing a movie library, built with a modern tech stack. This project features a robust admin dashboard, user authentication, and seamless integration with the OMDB API.

## 🚀 Live Preview & Screens

| Login Page                          | User Home                              | Admin Dashboard                                  |
| ----------------------------------- | -------------------------------------- | ------------------------------------------------ |
| ![Login](attachment/login-page.png) | ![Home](attachment/user-home-page.png) | ![Admin](attachment/admin-welcome-dashboard.png) |

## ✨ Key Features

- **User Side**: Search movies, view details, rate movies, and manage favorites.
- **Admin Side**:
  - Manage users and movies (Delete/Update).
  - **Smart Import**: Add movies by IMDb ID or Title(Year) directly from external APIs.
- **Security**: Role-based access control (ADMIN/USER) using JWT and Spring Security.
- **Database**: Persistent storage for movies, users, ratings, and favorites.

## 🛠️ Tech Stack

- **Frontend**: Angular 17, TypeScript, RxJS, Reactive Forms.
- **Backend**: Java 17, Spring Boot, Spring Data JPA, Spring Security (JWT).
- **Database**: MySQL / PostgreSQL.
- **External API**: OMDB API for movie metadata.

## 📁 Project Structure

- `movie-app-frontend/`: Angular source code.
- `movie-app-backend/`: Spring Boot REST API.
- `SQL-script/`: Database initialization scripts.
- `attachment/`: UI screenshots and documentation.

## 🔧 Installation & Setup

1.  **Database**: Execute the script in `SQL-script/movie_app_db.sql`.
2.  **Backend**:
    - Open `movie-app-backend` in IntelliJ/Eclipse.
    - Update `application.properties` with your DB credentials.
    - Run `MovieappApplication.java`.
3.  **Frontend**:
    - `cd movie-app-frontend`
    - `npm install`
    - `ng serve` (Access via http://localhost:4200)

---

Developed by **Seif Ihab** 🚀
