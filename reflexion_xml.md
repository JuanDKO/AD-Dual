# Gestión de Bases de Datos XML

## 2. Creación y Manipulación de Documentos XML (Criterios e, g)

En este proyecto, hemos implementado un **Gestor de Base de Datos XML Simulado** (`XmlDatabaseManager.java`) que utiliza el sistema de archivos local para almacenar colecciones (carpetas) y documentos (archivos .xml).

### Proceso de Manipulación (DOM y XPath)
Utilizamos la API **DOM (Document Object Model)** de Java para cargar el documento entero en memoria, lo que permite navegar y modificar el árbol de nodos con facilidad.

**Ejemplo de código para añadir un nodo (Fragmento de `XmlDatabaseManager.java`):**
```java
public boolean addNode(String collection, String file, String parentXPath, String tagName, String textContent) {
    // 1. Cargar Documento
    Document doc = loadDocument(collection, file);
    
    // 2. Buscar nodo padre usando XPath
    XPath xPath = XPathFactory.newInstance().newXPath();
    NodeList nodes = (NodeList) xPath.evaluate(parentXPath, doc, XPathConstants.NODESET);

    // 3. Crear y añadir nuevo elemento
    Element newElement = doc.createElement(tagName);
    newElement.setTextContent(textContent);
    nodes.item(0).appendChild(newElement);
    
    // 4. Guardar cambios
    return saveDocument(doc, collection, file);
}
```

## 3. Gestión de Colecciones (Criterio f)
Las colecciones se organizan como **directorios** en el sistema de archivos. 
- `createCollection("empleados")` -> Crea `xml_data/empleados/`
- `deleteCollection("pedidos")` -> Borra `xml_data/pedidos/` y su contenido.

**Reflexión sobre Mantenimiento Real:**
En un entorno real, las colecciones podrían organizarse por criterios temporales (ej. `facturas/2023/`, `facturas/2024/`) o por departamento (`rrhh/empleados.xml`, `ventas/pedidos.xml`). El uso de carpetas facilita backups parciales y permisos de acceso a nivel de sistema operativo.

---

## Criterios Específicos (XML)

### a) Ventajas e Inconvenientes de Base de Datos Nativa XML (NXD)

Una NXD (como eXist-db o BaseX) almacena XML de forma nativa, no como texto en archivos ni mapeado a tablas relacionales.

**Ventajas:**
1.  **Rendimiento:** Indexación específica para estructura de árbol XML. Consultas XPath/XQuery mucho más rápidas que parsear archivos de texto.
2.  **Granularidad:** Permite recuperar fragmentos (subárboles) sin leer todo el documento.
3.  **Estándares:** Soporte nativo de XQuery, XPath, XUpdate.

**Inconvenientes:**
1.  **Curva de Aprendizaje:** Requiere conocimientos de XQuery y administración específica.
2.  **Integración:** Menos común que SQL; puede requerir conectores específicos o drivers menos maduros.
3.  **Espacio:** Los índices XML pueden ocupar bastante espacio en disco.

**Comparativa con nuestra implementación (File System):**
Nuestra implementación es sencilla y portable, pero ineficiente para grandes volúmenes de datos, ya que requiere leer y escribir el archivo completo para cualquier cambio pequeño (DOM).

### b, c, d) Instalación, Configuración y Conexión
Dado que hemos optado por una solución "Embebida/Simulada" (`XmlDatabaseManager`), el "Gestor" es la propia aplicación Java.
- **Instalación:** Compilar el proyecto Java.
- **Configuración:** Definir la ruta raíz (`./xml_data`).
- **Conexión:** Instanciar la clase `new XmlDatabaseManager("./xml_data")`.

En un entorno con **eXist-db**, estos pasos implicarían:
1.  Descargar e instalar el servidor eXist-db.
2.  Iniciar el servicio en puerto 8080.
3.  Usar `XML:DB API` (similar a JDBC) con drivers como `xmldb:exist://localhost:8080/exist/xmlrpc`.

### e, f, g) Aplicaciones Desarrolladas
Se ha creado `XmlConsoleApp.java` que demuestra el ciclo completo:
1.  **Crear Colecciones** (f).
2.  **Añadir Documentos** (g).
3.  **Consultar Datos** (e) usando XPath (ej. listar empleados de IT).
4.  **Modificar/Eliminar Nodos** (g).
