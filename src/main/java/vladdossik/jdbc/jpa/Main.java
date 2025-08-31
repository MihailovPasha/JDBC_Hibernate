package vladdossik.jdbc.jpa;

import vladdossik.jdbc.jpa.service.UserService;
import vladdossik.jdbc.jpa.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Vlad", "SuperMentor", (byte) 24);
        System.out.println("User с именем - Vlad добавлен в базу данных");
        userService.saveUser("Alice", "WifeOfSuperMentor", (byte) 26);
        System.out.println("User с именем - Alice добавлен в базу данных");
        userService.saveUser("Paul", "Learner", (byte) 23);
        System.out.println("User с именем - Paul добавлен в базу данных");
        userService.saveUser("Ryan", "Gosling", (byte) 44);
        System.out.println("User с именем - Ryan добавлен в базу данных");

        System.out.println("Все пользователи:");
        userService.getAllUsers().forEach(user -> System.out.println(user.toString()));

        userService.cleanUsersTable();
        System.out.println("Таблица очищена");

        userService.dropUsersTable();
        System.out.println("Таблица удалена");
    }
}
