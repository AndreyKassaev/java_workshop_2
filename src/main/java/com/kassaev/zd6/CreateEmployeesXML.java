package com.kassaev.zd6;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public class CreateEmployeesXML {
    public static void main(String[] args) {
        try {
            List<Employee> employees = Arrays.asList(
                    new Employee(1, "Иван", "Иванов", 30, 50000),
                    new Employee(2, "Пётр", "Петров", 40, 70000),
                    new Employee(3, "Андрей", "Кассаев", 31, 62000)
            );

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.newDocument();

            // Корневой элемент
            Element root = doc.createElement("Employees");
            doc.appendChild(root);

            // Добавляем сотрудников
            for (Employee e : employees) {
                Element employee = doc.createElement("Employee");
                employee.setAttribute("id", String.valueOf(e.getId()));

                Element firstName = doc.createElement("FirstName");
                firstName.appendChild(doc.createTextNode(e.getFirstName()));
                employee.appendChild(firstName);

                Element lastName = doc.createElement("LastName");
                lastName.appendChild(doc.createTextNode(e.getLastName()));
                employee.appendChild(lastName);

                Element age = doc.createElement("Age");
                age.appendChild(doc.createTextNode(String.valueOf(e.getAge())));
                employee.appendChild(age);

                Element salary = doc.createElement("Salary");
                salary.appendChild(doc.createTextNode(String.valueOf(e.getSalary())));
                employee.appendChild(salary);

                root.appendChild(employee);
            }

            // Запись в файл Employees.xml
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(
                    new File("/home/akassaev/IdeaProjects/workshop/src/main/java/com/kassaev/zd6/Employees.xml")
            );
            transformer.transform(source, result);

            System.out.println("Employees.xml создан успешно!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
