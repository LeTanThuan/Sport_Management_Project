package Loginandsignup;

import java.util.ArrayList;

public class AccountManager {
    public static ArrayList<Account> danhSachTaiKhoan = new ArrayList<>();

    public static void themTaiKhoan(Account acc) {
        danhSachTaiKhoan.add(acc);
    }

    public static boolean kiemTraDangNhap(String username, String password) {
        for (Account acc : danhSachTaiKhoan) {
            if (acc.getUsername().equals(username) && acc.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}
