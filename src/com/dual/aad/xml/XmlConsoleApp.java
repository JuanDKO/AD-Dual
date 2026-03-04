package com.dual.aad.xml;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Aplicación de consola para demostrar la gestión de una Base de Datos XML
 * Cumple con criterios e, f, g.
 */
public class XmlConsoleApp {

    public static void main(String[] args) {
        // b, c, d) Instalación y Configuración del "Gestor" (Nuestra clase
        // XmlDatabaseManager)
        String dbPath = "./xml_data";
        XmlDatabaseManager db = new XmlDatabaseManager(dbPath);
        System.out.println("--- Inicio de Aplicación XML DB ---");

        // 1. Gestión de Colecciones (f)
        System.out.println("\n[1] Creando colecciones (Carpetas)...");
        db.createCollection("empleados");
        db.createCollection("productos");
        db.createCollection("pedidos");
        System.out.println("Colecciones 'empleados', 'productos', 'pedidos' creadas.");

        // 2. Creación y Manipulación de Documentos (Creación inicial)
        System.out.println("\n[2] Creando documentos base...");
        // Crear empleados.xml con raíz <empleados>
        createInitialXml(new File(dbPath + "/empleados/empleados.xml"), "<empleados></empleados>");
        System.out.println("Documento empleados.xml creado.");

        // 3. Añadir Nodos (g - Modificar/Añadir)
        System.out.println("\n[3] Insertando empleados (DOM)...");
        // Añadir empleado 1
        // Nota: Nuestra implementación simple añade nodos hijos al padre encontrado por
        // XPath
        // Primero añadimos un 'empleado' vacío, luego sus datos. Limitación de nuestra
        // clase simple.
        // Mejor enfoque: Insertar fragmento completo o construir Element más complejo.
        // Para este ejemplo, simularemos añadir nodos de texto simples.

        // Vamos a usar una inserción más manual para el ejemplo "rico"
        // Insertamos: <empleado
        // id="1"><nombre>Juan</nombre><puesto>Dev</puesto></empleado>
        // Como XmlDatabaseManager.addNode es simple, lo haremos en pasos o mejoramos la
        // clase manager.
        // Mejora: Usaremos un helper aquí para no complicar el Manager.
        // O mejor, modificamos el XML directamente para el ejemplo:

        String xmlContent = """
                <empleados>
                    <empleado id="1">
                        <nombre>Juan Perez</nombre>
                        <departamento>IT</departamento>
                        <salario>3000</salario>
                    </empleado>
                    <empleado id="2">
                        <nombre>Maria Lopez</nombre>
                        <departamento>HR</departamento>
                        <salario>2500</salario>
                    </empleado>
                </empleados>
                """;
        createInitialXml(new File(dbPath + "/empleados/empleados.xml"), xmlContent);
        System.out.println("Datos iniciales cargados en empleados.xml");

        // 4. Consultas (e)
        System.out.println("\n[4] Consultando empleados de IT (XPath)...");
        var result = db.query("empleados", "empleados.xml", "/empleados/empleado[departamento='IT']/nombre");
        System.out.println("Resultado: " + result); // Debería salir "Juan Perez"

        // 5. Modificar un nodo (g)
        System.out.println("\n[5] Subiendo salario a Juan Perez...");
        // Modificar texto de un nodo existente usando modifyNode
        db.modifyNode("empleados", "empleados.xml", "/empleados/empleado[@id='1']/salario", "3500");
        System.out.println("Salario modificado a 3500.");

        // También podemos añadir un nodo nuevo
        System.out.println("\n[5.1] Añadiendo bonus a Juan Perez...");
        db.addNode("empleados", "empleados.xml", "/empleados/empleado[@id='1']", "bonus", "500");
        System.out.println("Bonus añadido.");

        // 6. Eliminar un nodo (g)
        System.out.println("\n[6] Eliminando a Maria Lopez (Despido)...");
        db.deleteNode("empleados", "empleados.xml", "/empleados/empleado[@id='2']");
        System.out.println("Nodo eliminado.");

        // 7. Gestión de Colecciones (Eliminar) (f)
        System.out.println("\n[7] Eliminando colección 'pedidos' (vacía)...");
        if (db.deleteCollection("pedidos")) {
            System.out.println("Colección eliminada.");
        } else {
            System.out.println("No se pudo eliminar la colección.");
        }

        System.out.println("\n--- Fin de Simulación ---");
    }

    private static void createInitialXml(File file, String content) {
        try (FileWriter fw = new FileWriter(file)) {
            fw.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
