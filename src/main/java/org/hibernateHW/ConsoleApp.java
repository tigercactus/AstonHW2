package org.hibernateHW;

import org.hibernateHW.dao.UserDao;
import org.hibernateHW.dao.UserDaoImpl;
import org.hibernateHW.entity.User;
import org.hibernateHW.util.HibernateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Scanner;

public class ConsoleApp {
    private static final Logger logger = LoggerFactory.getLogger(ConsoleApp.class);
    private static final UserDao userDao = new UserDaoImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1 -> createUser();
                case 2 -> readUser();
                case 3 -> updateUser();
                case 4 -> deleteUser();
                case 5 -> listAllUsers();
                case 6 -> {
                    running = false;
                    System.out.println("Выход...");
                }
                default -> System.out.println("Неверный пункт. Попробуйте снова.");
            }
        }
        HibernateUtil.shutdown();
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("USER SERVICE:");
        System.out.println("1.Добавить пользователя");
        System.out.println("2.Найти пользователя по ID");
        System.out.println("3.Обновить пользователя");
        System.out.println("4.Удалить пользователя");
        System.out.println("5.Список всех пользователей");
        System.out.println("6.Выход");
    }

    private static void createUser() {
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Возраст: ");
        int age = readInt("");
        User user = new User(name, email, age);
        userDao.create(user);
        System.out.println("Пользователь создан с ID: " + user.getId());
    }

    private static void readUser() {
        int id = readInt("Введите ID пользователя: ");
        User user = userDao.findById(id);
        if (user == null) {
            System.out.println("Пользователь с ID " + id + " не найден.");
        } else {
            System.out.println("Найден: " + user);
        }
    }

    private static void updateUser() {
        int id = readInt("Введите ID пользователя для обновления: ");
        User user = userDao.findById(id);
        if (user == null) {
            System.out.println("Пользователь не найден.");
            return;
        }
        System.out.print("Новое имя (оставьте пустым если изменений нет " + user.getUsername() + "): ");
        String name = scanner.nextLine();
        if (!name.isBlank()) user.setUsername(name);
        System.out.print("Новый email (оставьте пустым есл изменений нет: " + user.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.isBlank()) user.setEmail(email);
        System.out.print("Новый возраст (0 если изменений нет: " + user.getAge() + "): ");
        int age = readInt("");
        if (age > 0) user.setAge(age);
        userDao.update(user);
        System.out.println("Пользователь обновлён.");
    }

    private static void deleteUser() {
        int id = readInt("Введите ID пользователя для удаления: ");
        User user = userDao.findById(id);
        if (user == null) {
            System.out.println("Пользователь не найден");
            return;
        }
        userDao.delete(user);
        System.out.println("Пользователь удалён");
    }

    private static void listAllUsers() {
        List<User> users = userDao.findAll();
        if (users.isEmpty()) {
            System.out.println("Нет пользователей.");
        } else {
            users.forEach(System.out::println);
        }
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Введите целое число");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // очистка буфера
        return value;
    }
}