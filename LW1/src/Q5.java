import java.util.Scanner;

class Circle{
    private double radius;

    public Circle(double r){
        radius=r;
    }

    public double Area(){
        return Math.PI*radius*radius;
    }

    public double Circumference(){
        return 2*Math.PI*radius;
    }

}
public class Q5 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter radius of inner circle: ");
        double radIn=scanner.nextDouble();

        System.out.print("Enter radius of outer circle: ");
        double radOut=scanner.nextDouble();

        Circle inner = new Circle(radIn);
        Circle outer = new Circle(radOut);

        double shadedArea= outer.Area()-inner.Area();

        System.out.printf("Area of shaded region:%.2f%n",shadedArea);
        System.out.printf("Circumference of inner circle:%.2f\n",inner.Circumference());
        System.out.printf("Circumference of outer circle:%.2f\n",outer.Circumference());

    }
}
