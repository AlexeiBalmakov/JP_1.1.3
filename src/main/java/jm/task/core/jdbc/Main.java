package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserServiceImpl userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Джон", "Траволта", (byte) 40);
        userService.saveUser("Илон", "Макс", (byte) 15);
        userService.saveUser("Доминик", "Торрето", (byte) 39);
        userService.saveUser("Вячеслав", "Доронин", (byte) 25);

        userService.getAllUsers().forEach(System.out::println);
        userService.cleanUsersTable();
        userService.dropUsersTable();
    }
}
