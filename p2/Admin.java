package p2;
public class Admin {
    private final String username = "admin";
    private final String password = "admin123";

    boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }
}