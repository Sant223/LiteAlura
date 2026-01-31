
# 📚 LiteAlura

**LiteAlura** es una aplicación desarrollada en **Java con Spring Boot** que permite buscar libros, registrarlos en una base de datos **PostgreSQL** y consultar información relacionada con libros y autores de manera sencilla y eficiente.

La aplicación está orientada a la gestión y consulta de libros obtenidos desde una API externa y almacenados localmente para su posterior análisis.

---

## 🚀 Funcionalidades

LiteAlura permite:

* 🔍 **Buscar libros por título**
* 💾 **Guardar libros y autores en una base de datos PostgreSQL**
* 👤 **Visualizar autores registrados**
* 🗓️ **Buscar autores que estaban vivos en un año determinado**
* 🌍 **Consultar libros según su idioma**
* 📖 **Listar todos los libros registrados**
* 🧠 **Evitar duplicados en libros y autores**

---

## 🛠️ Tecnologías utilizadas

* **Java 17+**
* **Spring Boot**
* **Spring Data JPA**
* **PostgreSQL**
* **Hibernate**
* **API externa de libros Gutendex**
* **Maven**
* **Jackson databind**

---

## 🗄️ Modelo de Datos

### 📘 Libro

* Título
* Idioma
* Número de descargas
* Autor

### 👤 Autor

* Nombre
* Año de nacimiento
* Año de fallecimiento
* Lista de libros

---

## ⚙️ Configuración del proyecto

### 1️⃣ Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/LiteAlura.git
cd LiteAlura
```

### 2️⃣ Configurar la base de datos

Crear una base de datos en PostgreSQL:

```sql
CREATE DATABASE litealura;
```

Configurar el archivo `application.properties` o `application.yml`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/litealura
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## 📋 Menú de opciones

La aplicación puede ofrecer un menú interactivo como:

1. Buscar libro por título
2. Listar libros registrados
3. Listar autores registrados
4. Buscar autores vivos en un año específico
5. Listar libros por idioma
0. Salir

---

## 📌 Objetivo del proyecto

Este proyecto tiene como objetivo:

* Practicar **Spring Boot y JPA**
* Trabajar con **consumo de APIs externas**
* Manejar **relaciones entre entidades**
* Implementar **persistencia con PostgreSQL**
* Reforzar buenas prácticas de desarrollo backend

---

## ✨ Autor
Santiago Monsalve
Proyecto desarrollado como parte del aprendizaje en **Java y Spring Boot** dentro del ecosistema **Alura**.

