public class operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        System.out.println("Algebraic Operation");
        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        int divide = a / b;
        int remainder = b % a;

        System.out.println(" sum is :" + sum);
        System.out.println("difference is :" + difference);
        System.out.println("product is :" + product);
        System.out.println("divide is :" + divide);
        System.out.println("remainder is :" + remainder);

        System.out.println("\nRelational Operators");

        boolean isEqual = (a == b);
        System.out.println(isEqual);
        System.out.println(a != b);
        System.out.println(a < b);
        System.out.println(a > b);

        System.out.println("\n Logical operators");

        boolean result = (a > 5) && (b < 30);

        System.out.println(result);
        System.out.println(!true);

        System.out.println("\n Assignment operators");

        System.out.println("value of a is" + " " + a);
        a += 20;
        System.out.println("value of a is" + " " + a);

        a -= 20;
        System.out.println("value of a is" + " " + a);

        a *= 20;
        System.out.println("value of a is" + " " + a);

        a /= 20;
        System.out.println("value of a is" + " " + a);

    }
}
