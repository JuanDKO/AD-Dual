package com.dual.aad.xml;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.*;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestor de Base de Datos XML (Simulado en Sistema de Archivos)
 * 2. Creación de una base de datos de práctica o carpeta de documentos XML.
 * 3. Gestión y organización de colecciones XML.
 */
public class XmlDatabaseManager {

    private final String rootDbPath;

    public XmlDatabaseManager(String rootDbPath) {
        this.rootDbPath = rootDbPath;
        File root = new File(rootDbPath);
        if (!root.exists()) {
            root.mkdirs();
        }
    }

    // f) createCollection
    public boolean createCollection(String collectionName) {
        File col = new File(rootDbPath, collectionName);
        return col.mkdirs();
    }

    // f) deleteCollection
    public boolean deleteCollection(String collectionName) {
        File col = new File(rootDbPath, collectionName);
        if (col.exists() && col.isDirectory()) {
            File[] files = col.listFiles();
            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }
            return col.delete();
        }
        return false;
    }

    private Document loadDocument(String collectionName, String filename) {
        try {
            File file = new File(rootDbPath + File.separator + collectionName, filename);
            if (!file.exists())
                return null;

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            return dBuilder.parse(file);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean saveDocument(Document doc, String collectionName, String filename) {
        try {
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);

            File file = new File(rootDbPath + File.separator + collectionName, filename);
            StreamResult result = new StreamResult(file);
            transformer.transform(source, result);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // g) addNode
    public boolean addNode(String collection, String file, String parentXPath, String tagName, String textContent) {
        try {
            Document doc = loadDocument(collection, file);
            if (doc == null)
                return false;

            XPath xPath = XPathFactory.newInstance().newXPath();
            NodeList nodes = (NodeList) xPath.evaluate(parentXPath, doc, XPathConstants.NODESET);

            if (nodes.getLength() > 0) {
                Node parent = nodes.item(0);
                Element newElement = doc.createElement(tagName);
                newElement.setTextContent(textContent);
                parent.appendChild(newElement);
                return saveDocument(doc, collection, file);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // g) modifyNode
    public boolean modifyNode(String collection, String file, String nodeXPath, String newTextContent) {
        try {
            Document doc = loadDocument(collection, file);
            if (doc == null)
                return false;

            XPath xPath = XPathFactory.newInstance().newXPath();
            NodeList nodes = (NodeList) xPath.evaluate(nodeXPath, doc, XPathConstants.NODESET);

            for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);
                node.setTextContent(newTextContent);
            }
            return saveDocument(doc, collection, file);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // g) deleteNode
    public boolean deleteNode(String collection, String file, String nodeXPath) {
        try {
            Document doc = loadDocument(collection, file);
            if (doc == null)
                return false;

            XPath xPath = XPathFactory.newInstance().newXPath();
            NodeList nodes = (NodeList) xPath.evaluate(nodeXPath, doc, XPathConstants.NODESET);

            for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);
                if (node.getParentNode() != null) {
                    node.getParentNode().removeChild(node);
                }
            }
            return saveDocument(doc, collection, file);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // e) query
    public List<String> query(String collection, String file, String expression) {
        List<String> results = new ArrayList<>();
        try {
            Document doc = loadDocument(collection, file);
            if (doc == null)
                return results;

            XPath xPath = XPathFactory.newInstance().newXPath();
            NodeList nodeList = (NodeList) xPath.evaluate(expression, doc, XPathConstants.NODESET);

            for (int i = 0; i < nodeList.getLength(); i++) {
                results.add(nodeList.item(i).getTextContent());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }
}
