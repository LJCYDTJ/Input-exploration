import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in); 

    System.out.print("Enter your name: ");
    String name = input.nextLine();

    System.out.print("Enter your age: ");
    int age = input.nextInt();
    input.nextLine();

    System.out.print("Enter a double: ");
    double num1 = input.nextDouble();
    input.nextLine();

    System.out.print("Enter a float: ");
    float num2 = input.nextFloat();
    input.nextLine(); 

    System.out.print("did you exercise today: ");
    boolean boolean1 = input.nextBoolean();
    input.nextLine(); 

    System.out.print("Enter a long: ");
    long num3 = input.nextLong();
    input.nextLine(); 

    System.out.print("Enter a short: ");
    short num4 = input.nextShort();
    input.nextLine(); 

    System.out.print("Enter a byte: ");
    byte num5 = input.nextByte();
    input.nextLine(); 

    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("double: " + num1);
    System.out.println("float: " + num2);
    System.out.println("boolean: " + boolean1);
    System.out.println("long: " + num3);
    System.out.println("short: " + num4);
    System.out.println("byte: " + num5);

    input.close();
  }
}