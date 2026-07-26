public class OddNumbers {
    public static void main(String[] args) {
        int count = 0; // to count how many odd numbers are printed
        int number = 1; // starting number

        System.out.println("First 10 odd numbers:");

        while (count < 10) {
            System.out.print(number + " ");
            number += 2; // move to the next odd number
            count++;
        }
    }
}
