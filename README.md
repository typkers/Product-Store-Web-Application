# ProductStore - E-Commerce Web App

This is a web application I built as a university project for my Web Systems Programming course. It is a simple online shop where users can browse items and admins can manage the store inventory.

## Technologies Used
* Backend: Java Spring Boot
* Security: Spring Security
* Database: H2 Database (In-Memory)
* Frontend: Thymeleaf, HTML5, CSS3
* Build Tool: Gradle

## Key Features
* Shopping Cart with Cookies: Users do not need to log in to use the cart. I used browser cookies via a CartCookieService to save items, so the cart stays saved even if the user refreshes or closes the browser.
* Roles and Security: I set up two roles using Spring Security. Normal users can browse products and add them to the cart. Admin users have access to a dashboard to add, edit, or delete products and categories.
* Automated Data Seeding: Every time the application starts, it automatically fills the database with sample products and test users so it is ready to test immediately.

## What I Learned
* Spring Boot Basics: I learned how controllers, services, and repositories work together to handle web requests and data.
* Web Security: I managed how to restrict pages based on user roles and handle user login states securely.
* State Management: I gained experience using browser cookies to store user data like a shopping cart without relying on a persistent backend database.
* Database Relationships: I learned how to link data models together, specifically connecting products to their respective categories using JPA annotations.
