import java.util.Scanner;

public class Q1 {
    public static void main(String[] args){
       Scanner scanner= new Scanner(System.in);

       System.out.println("Enter an odd lengthy word : ");
       String word= scanner.next();
       int length = word.length();
       System.out.println(word.charAt((length-1)/2));



    }
}
