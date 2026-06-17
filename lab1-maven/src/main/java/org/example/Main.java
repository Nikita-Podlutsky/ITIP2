package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Приложение запущено");

        Person person = new Person("Иван", 22);
        logger.info("Создан объект: имя = {}, возраст = {}", person.getName(), person.getAge());

        JsonSerializer serializer = new JsonSerializer();
        try {
            String json = serializer.toJson(person);
            logger.info("Сериализованный JSON: {}", json);

            Person restored = serializer.fromJson(json, Person.class);
            logger.info("Десериализован обратно: {} {}", restored.getName(), restored.getAge());
        } catch (Exception e) {
            logger.error("Ошибка при работе с JSON", e);
        }

        logger.info("Приложение завершено");
    }
}
