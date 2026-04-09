import java.util.Scanner;

public class sum {
  public static void main(String[] args) {
    Scanner ankan = new Scanner(System.in);
    int a, b, sum;
    System.out.print("Enter a:");
    a = ankan.nextInt();
    System.out.print("Enter b:");
    b = ankan.nextInt();
    sum = a + b;
    System.out.println("Sum is: " + sum);
    System.out.print("everything is working");
  }
}
