# 📦 Proyecto DUAL-Aad: Gestión de Inventario & XML

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![XML](https://img.shields.io/badge/XML-DOM%2FXPath-orange?style=for-the-badge)

> **Desarrollo de Aplicaciones Multiplataforma - Acceso a Datos**
>
> Este proyecto implementa una solución completa para la gestión de datos relacionales (MySQL) y jerárquicos (XML), incluyendo una aplicación gráfica para control de inventario y un gestor documental XML simulado.

---

## 📑 Tabla de Contenidos
1. [Descripción General](#-descripción-general)
2. [Estructura del Proyecto](#-estructura-del-proyecto)
3. [Módulo SQL (Inventario)](#-módulo-sql-gestión-de-inventario)
4. [Módulo XML (Gestor Documental)](#-módulo-xml-gestor-documental)
5. [Documentación y Reflexiones](#-documentación-y-reflexiones)

---

## 🚀 Descripción General

El objetivo de esta práctica es demostrar la capacidad de interactuar con dos tipos fundamentales de persistencia de datos:

*   **Bases de Datos Relacionales (SQL)**: Conexión JDBC, transacciones ACID y operaciones CRUD completas.
*   **Bases de Datos Nativas/Documentales (XML)**: Manipulación del DOM, consultas XPath y gestión de colecciones en sistema de archivos.

---

## 📂 Estructura del Proyecto

```plaintext
DUAL-Aad/
├── src/com/dual/aad/
│   ├── App.java                 # 🖥️ GUI Principal (Swing) - Login & CRUD
│   ├── DatabaseManager.java     # 🔌 Conector MySQL & DAO
│   └── xml/
│       ├── XmlConsoleApp.java   # 📟 Demo Consola para Gestor XML
│       └── XmlDatabaseManager.java # ⚙️ Motor de BD XML (DOM/XPath)
├── schema_mysql.sql             # 🗄️ Script SQL (Tablas + Transacciones)
├── catalogo_empresarial.xml     # 📄 Ejemplo XML Real 1
├── ejemplo_factura.xml          # 📄 Ejemplo XML Real 2
├── reflexion_integridad.md      # 📝 Documentación Teoría SQL
└── reflexion_xml.md             # 📝 Documentación Teoría XML
```

---

## 🛠️ Módulo SQL: Gestión de Inventario

Aplicación de escritorio con interfaz gráfica **Swing** para administrar productos.

### ✨ Características
-   **Login Seguro**: Autenticación contra tabla de usuarios en MySQL.
-   **CRUD Completo**: Crear, Leer, Actualizar y Borrar productos.
-   **Transacciones**: Soporte para operaciones atómicas (COMMIT/ROLLBACK).
-   **Diseño**: Interfaz limpia usando componentes nativos de Java.

### ⚙️ Configuración y Ejecución

**1. Requisitos Previos**
-   MySQL Server en ejecución.
-   Java Development Kit (JDK) 21 o superior.
-   Driver JDBC `mysql-connector-j`.

**2. Preparar Base de Datos**
Ejecuta el script `schema_mysql.sql` en tu cliente SQL favorito (DBeaver, Workbench) para crear la BD y las tablas necesarias.

**3. Ejecutar la Aplicación**

```bash
# Compilar
javac -d . src/com/dual/aad/*.java

# Ejecutar (Windows) - Asegúrate de tener el .jar del conector
java -cp ".;mysql-connector-j-8.3.0.jar" com.dual.aad.App

# Ejecutar (Linux/Mac)
java -cp .:mysql-connector-j-8.3.0.jar com.dual.aad.App
```

🔐 **Credenciales por defecto**:
*   Usuario: `admin`
*   Password: `admin123`

---

## 🌲 Módulo XML: Gestor Documental

Motor de base de datos XML "Embebido" que utiliza el sistema de archivos para almacenar **Colecciones** (directorios) y **Documentos** (archivos .xml).

### ✨ Características
-   **DOM Parser**: Lectura y escritura de documentos XML completos en memoria.
-   **Consultas XPath**: Extracción precisa de nodos y valores.
-   **Gestión de Colecciones**: API para crear y borrar grupos de documentos.
-   **Manipulación de Nodos**: Insertar y borrar elementos XML programáticamente.

### ⚙️ Ejecución de la Demo

No requiere configuración externa. La aplicación creará una carpeta `./xml_data` automáticamente.

```bash
# Compilar
javac -d . src/com/dual/aad/xml/*.java

# Ejecutar
java com.dual.aad.xml.XmlConsoleApp
```

---

## 📚 Documentación y Reflexiones

El proyecto incluye documentación detallada sobre las decisiones de diseño y conceptos teóricos aplicados:

| Archivo | Contenido |
| :--- | :--- |
| [`reflexion_integridad.md`](./reflexion_integridad.md) | Análisis de integridad referencial, transacciones ACID y uso de SQL. |
| [`reflexion_xml.md`](./reflexion_xml.md) | Estudio sobre bases de datos nativas XML, ventajas/desventajas y uso de DOM/XPath. |
| [`auditoria_proyecto.md`](./auditoria_proyecto.md) | Checklist de cumplimiento de requisitos del proyecto. |

---

_Desarrollado para el módulo de Acceso a Datos - Ciclo Formativo de Grado Superior_
