import java.util.Scanner;
public class Q2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the First name: ");
        String firstName = scanner.next();

        System.out.print("Enter the Middle name: ");
        String middleName = scanner.next();

        System.out.print("Enter the Last name: ");
        String lastName = scanner.next();

        System.out.println(lastName+","+firstName+" "+middleName.toUpperCase().charAt(0));





    }

}
