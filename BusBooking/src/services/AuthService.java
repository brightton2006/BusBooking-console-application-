package services;

import models.User;
import utils.FileUtil;
import java.util.*;

public class AuthService {

    public static User login(String username, String password) {
        List<String> users = FileUtil.readFile("data/users.txt");

        for (String u : users) {
            String[] data = u.split(",");
            if (data[0].equals(username) && data[1].equals(password)) {
                return new User(data[0], data[1], data[2]);
            }
        }
        return null;
    }

    public static void register(String username, String password) {
        FileUtil.writeToFile("data/users.txt", username + "," + password + ",USER");
    }
}