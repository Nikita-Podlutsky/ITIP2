package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.stringutils.StringProcessor;

import java.io.InputStream;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Программа запущена");

        InputStream is = Main.class.getResourceAsStream("/build-passport.properties");
        if (is != null) {
            try {
                Properties props = new Properties();
                props.load(is);
                logger.info("Сборка: пользователь={}, время={}",
                        props.getProperty("build.user"),
                        props.getProperty("build.time"));
            } catch (Exception e) {
                logger.error("Ошибка чтения build-passport.properties", e);
            }
        }

        System.out.println("Введите строку:");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        String reversed = StringProcessor.reverse(input);
        String capitalized = StringProcessor.capitalize(input);
        boolean palindrome = StringProcessor.isPalindrome(input);

        logger.info("Исходная строка: {}", input);
        logger.info("Перевёрнутая строка: {}", reversed);
        logger.info("С заглавной буквы: {}", capitalized);
        logger.info("Палиндром: {}", palindrome);

        logger.info("Программа завершена");
    }
}
