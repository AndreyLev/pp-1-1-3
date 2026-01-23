package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // реализуйте алгоритм здесь
        UserService userService = new UserServiceImpl();
        userService.createUsersTable();
        userService.saveUser("Andrei", "Balashov", (byte) 26);
        userService.saveUser("Viktor", "Stepanov", (byte) 22);
        userService.saveUser("Sergei", "Chelishev", (byte) 43);
        userService.saveUser("Gennadiy", "Petrov", (byte) 35);
        userService.removeUserById(2);
        userService.removeUserById(-1);
        userService.getAllUsers().forEach(System.out::println);
        userService.cleanUsersTable();
        
      //  userService.dropUsersTable();
    }
}
