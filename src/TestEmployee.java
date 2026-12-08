import model.User;
import service.AuthService;

public class TestEmployee {

    public static void main(String[] args) {

        AuthService authService = new AuthService();

        User user =
                authService.login("amit", "wrong123");

        if (user != null) {

            System.out.println("Login Successful!");

            System.out.println("Username: "
                    + user.getUsername());

            System.out.println("Role: "
                    + user.getRole());

            System.out.println("Employee ID: "
                    + user.getEmployeeId());

        } else {

            System.out.println("Login Failed!");
        }
    }
}