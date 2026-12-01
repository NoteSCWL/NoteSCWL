package NotePackage;

public class NoteClass {
    // Recursive Method 1
    // 5
    public static void sayHi(int n) {
        // base case
        if (n==0) {
            System.out.println("Done");
            return;
        }
        // Recursive Case
        else {
            System.out.println("Hi");
            sayHi(--n);
        }
    }
    public void countBackwards(int n) {
        if (n==0) {
            System.out.println(" Done Counting");
        } else {
            System.out.print(" " + n);
            countBackwards(--n);
        }
    }
    public int factorial(int n) {
        // base case
        if (n==0 || n==1) {
            return 1;
        } else {
            return n*factorial(n-1);
        }
    }
    public static int fibonnaci(int n) {
        if (n==0||n==1) {
            return 1;
        } else {
            return (fibonnaci(n-1)) + fibonnaci(n-2);
        }
    }
}
