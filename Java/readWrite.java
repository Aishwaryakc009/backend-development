
import java.util.Scanner;
import java.io.File;

public class readWrite {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name :");
        String name = sc.nextLine();
        System.out.println("hello" + " " + name + " !");

        try {

            File myObj = new File("C:/Users/aishw/OneDrive/Attachments/Desktop/New Text Document.txt");
            Scanner myReader = new Scanner(myObj);

            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
            myReader.close();

        } catch (Exception e) {
            System.out.println("error in reading file");
        }
        sc.close();
    }
}
