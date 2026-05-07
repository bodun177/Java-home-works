
import java.lang.reflect.Method;

public class Main {

    @SuppressWarnings("unused")
    public static void main(String[] args) {

        UserService service = new UserService();

        Method[] methods = UserService.class.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(AuthRequired.class)) {
                System.out.println(
                        "Method " + method.getName() +
                                " requires authorization (@AuthRequired present)"
                );
            } else {
                System.out.println(
                        "Method " + method.getName() +
                                " does NOT require authorization"
                );
            }
        }
    }
}
