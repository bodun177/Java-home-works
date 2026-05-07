@AuthRequired
public class UserService {

    @AuthRequired
    public void getUserById(int id) {
        System.out.println("User with id = " + id);
    }

    public void publicMethod() {
        System.out.println("Public method");
    }
}
