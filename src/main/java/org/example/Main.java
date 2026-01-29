package org.example;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("Alex", 30),
                new User("John", 25),
                new User("Maria", 40),
                new User("Anna", 35),
                new User("Bob", 50),
                new User("Bob", 50),
                new User("John", 25),
                new User("Kate", 45),
                new User("Tom", 20)
        );

        UserService userService = new UserService();
        List<User> top5Oldest = userService.getTop5Oldest(users);

        top5Oldest.forEach(System.out::println);
    }
}

