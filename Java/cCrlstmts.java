public class cCrlstmts {
    public static void main(String[] args) {
        demoif();
        switchoperation();
    }

    private static void demoif() {

        boolean condition = true;

        if (condition) {
            System.out.println("Enter the if statement:");
        }
        int a = 5;
        int b = 10;

        if (a > b) {
            System.out.println("a is greater than b");
        } else if (b > a) {
            System.out.println("b is greater than a");
        } else {
            System.out.println(" a and b are equal");
        }
    }

    private static void switchoperation() {

        int a = 15;
        int b = 25;
        String operation = "*";

        switch (operation) {
            case "+":
                System.out.println(a + b);
                break;
            case "-":
                System.out.println(a - b);
                break;
            case "*":
                System.out.println(a * b);
                break;
            case "/":
                System.out.println(a / b);
                break;
            case "%":
                System.out.println(a % b);
                break;
            default:
                System.out.println("Operation doesnt catch any operator");
                break;

        }
    }

}
