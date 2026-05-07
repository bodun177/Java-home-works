public class Methods {

    private void check(int a, int b) throws IllegalAccessException, MyException {
        if (a < 0 && b < 0) {
            throw new IllegalArgumentException("a < 0 and b < 0");
        }
        if ((a == 0 && b != 0) || (a != 0 && b == 0)) {
            throw new ArithmeticException("a=0 and b!=0 or a!=0 and b=0");
        }
        if (a == 0 && b == 0) {
            throw new IllegalAccessException("a = 0 and b = 0");
        }
        if (a > 0 && b > 0) {
            throw new MyException("a > 0 and b > 0");
        }
    }

    public void sum(int a, int b) throws IllegalAccessException, MyException {
        check(a, b);
        int sum = a + b;
        System.out.println("The sum is: " + sum);
    }

    public void sub(int a, int b) throws IllegalAccessException, MyException {
        check(a, b);
        int sub = a - b;
        System.out.println("The subtraction is: " + sub);
    }

    public void mul(int a, int b) throws IllegalAccessException, MyException {
        check(a, b);
        int mul = a * b;
        System.out.println("The multiplication is: " + mul);
    }

    public void div(int a, int b) throws IllegalAccessException, MyException {
        check(a, b);
        int div = a / b;
        System.out.println("The division is: " + div);
    }
}
