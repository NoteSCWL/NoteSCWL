import MyPackage.MyClass;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        do {
            System.out.println("---------------------------------------------");
            System.out.println("             M E N U   O P T I O N S");
            System.out.println("---------------------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.println("---------------------------------------------");
            try {
            System.out.print("Enter your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
            case 1:
                System.out.print("Enter temperature in Celsius: ");
                double celsius = sc.nextDouble();
                System.out.println("Fahrenheit: " + MyClass.CelciusToFahrenheit(celsius));
            break;
            case 2:
                System.out.print("Enter a number: ");
                int num = sc.nextInt();

                if (MyClass.IsEven(num) == 1) {
                    System.out.println(num + " is an even number.");
                } else {
                    System.out.println(num + " is an odd number.");
                }
            break;
            case 3:
                System.out.print("Enter inches: ");
                double inches = sc.nextDouble();

                MyClass.InchesToCmConverter(inches);
            break;
            case 4:
                System.out.print("Enter length: ");
                double length = sc.nextDouble();

                System.out.print("Enter width: ");
                double width = sc.nextDouble();

                System.out.println("Area: " + MyClass.AreaOfARectangle(length, width));
            break;
            case 5:
                System.out.print("Enter starting number: ");
                int s = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter ending number: ");
                int e = Integer.parseInt(sc.nextLine());

                System.out.println("Sum: " + MyClass.addRangeOfNumbers(s, e));
            break;
            case 0:
                System.out.println("Exiting program...");
            break;
            default:
                System.out.println("Invalid choice! Please enter a number between 0 and 5.");
            }

            } catch (NumberFormatException ex) {
                System.out.println("Invalid input! Please enter numbers only.");
            }

            System.out.println();

        } while (choice != 0);

        sc.close();
    }
}