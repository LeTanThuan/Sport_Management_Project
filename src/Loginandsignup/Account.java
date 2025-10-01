package Loginandsignup;

public class Account {

    private String FullName;
    private String username;
    private String password;

    public Account() {
    }

    public Account(String FullName, String username, String password) {
        this.FullName = FullName;
        this.username = username;
        this.password = password;
    }

    public String getFullName() {
        return FullName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

}
