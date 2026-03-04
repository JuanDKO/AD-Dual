# Documentación y Reflexiones

## 3. Simulación de Transacciones e Integridad

### Integridad y Consistencia
En bases de datos relacionales, la integridad se refiere a la corrección y completitud de los datos. Las transacciones (como se muestran en `schema_mysql.sql` y `DatabaseManager.java`) aseguran que un conjunto de operaciones se trate como una unidad indivisible (ACID).

- **Atomicidad**: Todo o nada. Si falla una inserción en una cadena de operaciones (ej. factura con múltiples líneas), se deshacen todas (`ROLLBACK`).
- **Consistencia**: La base de datos pasa de un estado válido a otro válido.
- **Aislamiento**: Las transacciones concurrentes no interfieren entre sí hasta que se confirman.
- **Durabilidad**: Una vez confirmado (`COMMIT`), los datos persisten incluso ante fallos del sistema.

**Reflexión en entorno real**:
En una empresa, esto es crítico para sistemas financieros o de inventario. Por ejemplo, al realizar una venta:
1. Se descuenta stock.
2. Se crea la factura.
3. Se actualiza el saldo del cliente.
Si el paso 3 falla (ej. cliente sin fondos o error de red), NO se debe descontar el stock ni generar factura. Aquí el `ROLLBACK` es esencial para no tener inventarios fantasmas o facturas impagadas registradas como válidas.

### Uso de XML en la Empresa

El XML (eXtensible Markup Language) sigue siendo vital en muchos sectores empresariales para el intercambio de datos estructurados entre sistemas heterogéneos (B2B).

**Contextos de uso**:
1. **Facturación Electrónica**: Estándares como FacturaE en España o UBL en Europa.
2. **Configuración de Sistemas**: Archivos `web.xml`, `pom.xml` (Maven), configuraciones de Spring, etc.
3. **Integración de Servicios Legacy**: Muchos servicios SOAP antiguos (aun muy usados en banca y seguros) usan XML.
4. **Feeds de Datos**: RSS para noticias o catálogos de productos para marketplaces.

**Ventajas vs JSON/CSV/SQL**:
- **Ventajas**: 
    - Auto-descriptivo y extensible.
    - Soporte robusto de esquemas (XSD) para validación estricta de tipos y estructuras (algo que JSON Schema intenta emular pero XML tiene nativo).
    - Espacios de nombres (Namespaces) para evitar conflictos en vocabularios complejos.
- **Inconvenientes**:
    - Verbosidad: Ocupa más espacio que JSON o CSV.
    - Complejidad de parseo: Requiere más recursos de CPU/Memoria que JSON.
    - Menos "nativo" para el desarrollo web moderno (donde JSON es el rey junto con JavaScript).

## Criterios Cumplidos en el Proyecto

a) **Ventajas e inconvenientes de conectores**: Se utiliza JDBC (`mysql-connector-java`), que permite cambiar de base de datos solo cambiando el driver y la URL, aunque requiere gestionar conexiones manualmente. JPA/Hibernate abstraería esto más pero añade complejidad.
b) **Gestores**: Se utiliza MySQL como gestor de base de datos independiente. La implementación de SQLite (embebido) fue eliminada para consolidar el proyecto en Java/MySQL.
c) **Conector idóneo**: `mysql-connector-java` para MySQL.
d) **Conexión establecida**: Clase `DatabaseManager.java`.
e) **Estructura definida**: Archivo `schema_mysql.sql`.
f, h) **Aplicaciones**: CRUD completo en `App.java`.
g) **Objetos de resultado**: Uso de `ResultSet` y mapeo a objetos/arrays Java.
i) **Eliminación de recursos**: Bloques `try-catch-finally` o `try-with-resources` para cerrar `Connection`, `Statement` y `ResultSet`.
j) **Transacciones**: Método `transaccionSimulada()` con `setAutoCommit(false)`.
