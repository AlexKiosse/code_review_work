public class Calculator {
    public int add(int a, int b) {
        long result = (long) a + b;
        return (int) result;
    }

    public int dif(int a, int b) {
        long result = (long) a - b;
        return (int) result;
    }

    public int div(int a, int b) {
        if (b == 0) {
            System.err.println("деление на ноль");
            return 0;
        }
        return a / b;
    }

    public int times(int a, int b) {
        long result = (long) a * b;
        return (int) result;
    }

    public int solver() {
        // (10 + 5) * 2 - (4 / 2) = 28
        int sum = add(10, 5);        // 15
        int product = times(sum, 2); // 30
        int quotient = div(4, 2);    // 2
        return dif(product, quotient); // 30 - 2 = 28
    }
    }
