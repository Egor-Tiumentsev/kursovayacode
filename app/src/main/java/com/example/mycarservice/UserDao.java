package com.example.mycarservice;

import java.util.ArrayList;
import java.util.List;

public class UserDao {
    private static List<User> users = new ArrayList<>();
    private static int idCounter = 1;

    // Статический блок для инициализации тестовых пользователей
    static {
        users.add(new User("mechanic", "1234", "mechanic@service.com", "+79991112233", "mechanic"));
        users.add(new User("client", "1234", "client@mail.com", "+79994445566", "client"));
        users.get(0).setId(idCounter++);
        users.get(1).setId(idCounter++);
    }

    // Добавить пользователя
    public static boolean addUser(User user) {
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return false; // пользователь уже существует
            }
        }
        user.setId(idCounter++);
        users.add(user);
        return true;
    }

    // Найти пользователя по логину и паролю
    public static User findUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    // Найти пользователя по логину
    public static User findUserByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    // Получить всех пользователей
    public static List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}