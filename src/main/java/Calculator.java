public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int dif(int a, int b) {
        return a - b;
    }

    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль!");
        }
        return a / b;
    }

    public int times(int a, int b) {
        return a * b;
    }

    public int solver() {
        int a = 10;
        int b = 4;
        int sum = add(a, b);
        int diff = dif(a, b);
        int product = times(sum, diff);
        return div(product, 2);
    }
}