import java.util.Scanner;

public class Q3 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter the length in cm");
        float length = scanner.nextFloat();;

        float inch = length/2.54f;
        int feet= (int) (inch/12);

        inch=inch%12;

        System.out.printf("%.2f cm is equal to %d feet and %.2f inches ",length,feet,inch);

        scanner.close();
    }
}
