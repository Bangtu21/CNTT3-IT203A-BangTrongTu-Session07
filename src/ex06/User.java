package ex06;

public class User {
    private final int id;
    private String userName;
    private String password;

    public User(int id, String userName, String password) {
        this.id = id;
        this.userName = userName;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Người dùng: " +
                "id: " + id +
                ", Tên: '" + userName + '\'' +
                ", Mật khẩu: '" + password + '\'' +
                '}';
    }
}
