# 📱 Proyecto CRUD - Spring Boot + React Native

## 👨‍🎓 Autor
Nombre del estudiante: ______________________

---

## 📌 Descripción del proyecto

Este proyecto es una aplicación cliente-servidor que integra un backend desarrollado en Spring Boot con una aplicación móvil desarrollada en React Native utilizando Expo.

La aplicación permite realizar operaciones CRUD (Crear, Leer, Actualizar y Eliminar) sobre una entidad de productos.

---

## ⚙️ Tecnologías utilizadas

- Java + Spring Boot
- Spring Data JPA
- Base de datos en memoria H2
- React Native (Expo)
- Axios
- Node.js

---

## 📦 Entidad utilizada

**Producto**
- id
- nombre
- precio

---

## 🔗 Endpoints del backend

- GET /productos → Listar productos
- POST /productos → Crear producto
- PUT /productos/{id} → Actualizar producto
- DELETE /productos/{id} → Eliminar producto

---

## 📱 Funcionalidades de la app móvil

- Listar productos desde la API
- Crear nuevos productos
- Actualizar productos existentes
- Eliminar productos
- Conexión real con backend usando Axios

---

## 🌐 Conexión entre sistemas

La aplicación móvil consume la API REST del backend Spring Boot utilizando la dirección IP local del servidor para permitir la comunicación entre dispositivos.

Ejemplo:
http://192.168.20.26:8080/productos

---

## 📸 Evidencias

- Backend ejecutándose en Spring Boot
- Pruebas en Postman (GET, POST, PUT, DELETE)
- App móvil funcionando en Expo Go

---

## 🚀 Estado del proyecto

✔ CRUD completo funcionando  
✔ Conexión backend + frontend móvil  
✔ Proyecto listo para entrega académica
