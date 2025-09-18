package com.kassaev.zd6;

import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class UniqueElementNames {
    public static void main(String[] args) {
        try {
            // Путь к XML-документу (можно взять students.xml)
            File xmlFile = new File("/home/akassaev/IdeaProjects/workshop/src/main/java/com/kassaev/zd6/students.xml");

            // Создаём SAX-парсер
            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setNamespaceAware(true); // включаем поддержку namespace
            SAXParser saxParser = factory.newSAXParser();

            // Коллекция для хранения уникальных имён
            Set<String> uniqueNames = new HashSet<>();

            // Обработчик событий
            DefaultHandler handler = new DefaultHandler() {
                @Override
                public void startElement(String uri, String localName, String qName, Attributes attributes) {
                    // localName может быть пустым, если namespaceAware = false
                    String name = (localName != null && !localName.isEmpty()) ? localName : qName;
                    uniqueNames.add(name);
                }
            };

            // Парсим файл
            saxParser.parse(xmlFile, handler);

            // Выводим результат
            System.out.println("Уникальные локальные имена элементов:");
            uniqueNames.forEach(System.out::println);
            System.out.println("Всего уникальных имён: " + uniqueNames.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
