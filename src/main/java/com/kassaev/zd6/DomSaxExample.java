package com.kassaev.zd6;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class DomSaxExample {
    public static void main(String[] args) {
        try {
            // Файл с исходными данными
            File inputFile = new File("/home/akassaev/IdeaProjects/workshop/src/main/java/com/kassaev/zd6/students.xml");

            // Создаём фабрику и билдер для парсинга XML
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            // Парсим XML в объект Document
            Document doc = dBuilder.parse(inputFile);
            doc.getDocumentElement().normalize();

            System.out.println("Корневой элемент: " + doc.getDocumentElement().getNodeName());

            // Добавляем нового студента
            Element root = doc.getDocumentElement(); // <Students>

            Element newStudent = doc.createElement("Student");
            newStudent.setAttribute("id", "999");

            Element firstName = doc.createElement("FirstName");
            firstName.appendChild(doc.createTextNode("Андрей"));
            newStudent.appendChild(firstName);

            Element lastName = doc.createElement("LastName");
            lastName.appendChild(doc.createTextNode("Кассаев"));
            newStudent.appendChild(lastName);

            Element group = doc.createElement("Group");
            group.appendChild(doc.createTextNode("CS102"));
            newStudent.appendChild(group);

            Element grade = doc.createElement("Grade");
            grade.appendChild(doc.createTextNode("5.0"));
            newStudent.appendChild(grade);

            // Добавляем нового студента в корень
            root.appendChild(newStudent);

            // Записываем результат в новый файл
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(
                    new File("/home/akassaev/IdeaProjects/workshop/src/main/java/com/kassaev/zd6/students_out.xml")
            );
            transformer.transform(source, result);

            System.out.println("Новый студент добавлен и файл сохранён: students_out.xml");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
