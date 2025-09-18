package com.kassaev.zd6;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class ReadEmployeesDOM {
    public static void main(String[] args) {
        try {
            File xmlFile = new File("/home/akassaev/IdeaProjects/workshop/src/main/java/com/kassaev/zd6/Employees.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            System.out.println("Корневой элемент: " + doc.getDocumentElement().getNodeName());

            NodeList nList = doc.getElementsByTagName("Employee");

            for (int i = 0; i < nList.getLength(); i++) {
                Node node = nList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element elem = (Element) node;
                    String id = elem.getAttribute("id");
                    String firstName = elem.getElementsByTagName("FirstName").item(0).getTextContent();
                    String lastName = elem.getElementsByTagName("LastName").item(0).getTextContent();
                    String age = elem.getElementsByTagName("Age").item(0).getTextContent();
                    String salary = elem.getElementsByTagName("Salary").item(0).getTextContent();

                    System.out.printf("ID: %s, Name: %s %s, Age: %s, Salary: %s%n",
                            id, firstName, lastName, age, salary);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
