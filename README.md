# 🛒 Quick Commerce Inventory API

![Java](https://img.shields.io/badge/Java-25-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5+-brightgreen.svg)
![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)

A lightweight, production-ready RESTful API built with **Spring Boot** and **MySQL** to manage real-time inventory for quick-commerce fulfillment centers. 

## 🚀 Features
* **RESTful Architecture:** Clean API design following standard HTTP verbs.
* **Spring Data JPA:** Abstracted data-access layer for seamless MySQL integration and ORM.
* **ACID Compliance:** Enforced transactional integrity for critical stock-update operations.

## ⚙️ Endpoints
* `GET /api/v1/inventory` - Retrieve all warehouse inventory.
* `POST /api/v1/inventory` - Ingest a new SKU into the system.
* `PUT /api/v1/inventory/{id}` - Update real-time stock quantity levels.

## 🛠️ Tech Stack
* **Backend:** Java 25, Spring Boot, Spring Web
* **Database:** MySQL, Hibernate / Spring Data JPA
* **Build Tool:** Maven
