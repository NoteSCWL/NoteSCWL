package MyPackage;

public class MyClass {
    public static double CelciusToFahrenheit(double celsius) {
        double fahrenheit = (celsius * 1.8) + 32;
        System.out.println(celsius + "C is equal to " + fahrenheit + "F");
        return fahrenheit;
    }
    public static int IsEven(int n) {
        if ( n % 2 == 0) {
            System.out.println("Even");
            return 1;
        } else {
            System.out.println("Odd");
            return 0;
        }
    }
    public static void InchesToCmConverter (double inches) {
        double cm = inches * 2.54;
        System.out.println(inches + " inches is equal to " + cm + " cm");
    }
    public static double AreaOfARectangle(double length, double width) {
        double area = length * width;
        System.out.println("The area is: " + area);
        return area;
    }
    public static void addRangeOfNumbers(int s, int e) {
        if (e < s) {
            System.out.println("DONE! " + e);
        } else {
            s += e;
            addRangeOfNumbers(s, e--);
        }
    }
    public static void main(String[] args) {
        CelciusToFahrenheit(25);
        IsEven(10);
        IsEven(7);
        InchesToCmConverter(10);
        AreaOfARectangle(5, 10);
        addRangeOfNumbers(2,5 );
    }
}
