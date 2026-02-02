package ex06;

public class Main {
    public static void main(String[] args) {
        User u1 = new User(1, "Bàng Trọng Tú", "123");
        User u2 = new User(2, "Đàm Thế Huy", "456");
        User u3 = new User(3, "Nguyễn Anh Tuân", "789");

        UserManager.addUser(u1);
        UserManager.addUser(u2);
        UserManager.addUser(u3);

        System.out.println("===Kiểm tra đăng nhập===");

        // Đăng nhập thành công
        boolean check1 = UserManager.checkLogin("Bàng Trọng Tú", "123");
        if(check1==true){
            System.out.println("Đăng nhập thành công");
        }else{
            System.out.println("Đăng nhập thất bại");
        }

        // Đăng nhập thất bại
        boolean check2 = UserManager.checkLogin("Đàm Thế Huy", "123");
        if(check2==true){
            System.out.println("Đăng nhập thành công");
        }else{
            System.out.println("Đăng nhập thất bại");
        }
    }
}
