package ex06;

import java.util.ArrayList;

public class UserManager {
    private static ArrayList<User> users = new ArrayList<>();

    // Thêm user
    public static void addUser(User u) {
        users.add(u);
    }

    // Check login
    public static boolean checkLogin(String userName, String password){
        for (User u: users){
            if (u.getUserName().equals(userName) && u.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}
