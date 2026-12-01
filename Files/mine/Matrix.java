import java.util.Scanner;
public class Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repeat;
        do {
        int[][] matrix = new int[3][3];
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix.length; c++) {
                System.out.print("Enter number for [" + r + "][" + c + "]: ");
                matrix[r][c] = sc.nextInt();
            }
        }
        int csum = 0, diagsum1 = 0, diagsum2= 0;
        System.out.println("------------------------------ARRAY------------------------------\n                                                        Row Sum:          \n");
        for (int r = 0; r < matrix.length; r++) {
            int rsum = 0;
            for (int c = 0; c < matrix[r].length; c++) {
                System.out.printf("%15d", matrix[r][c]);
                rsum += matrix[r][c];
            }
            System.out.print("               " + rsum + "\n");
            }
        System.out.println("------------------------------------------------------------------------------\nColumn Sum:");
        for (int c = 0; c < matrix[0].length; c++) {
            csum = 0;
            for (int r = 0; r < matrix.length; r++) {
                csum += matrix[r][c];
            }
            System.out.printf("%15d", csum);
        }
        System.out.println("\n------------------------------------------------------------------------------");
        for (int i = 0; i < 3; i++) {
            diagsum1 += matrix[i][i];
            diagsum2 += matrix[i][2 - i];
        }
        System.out.println("Diagonal Sum1: " + diagsum1 + "\nDiagonal Sum2: " + diagsum2 + "\n-------------------------------------------------------------------------------");
            System.out.print("Try again? (Y/N): ");
            repeat = sc.next();
        } while (repeat.equalsIgnoreCase("Y") && !repeat.equalsIgnoreCase("N"));
    sc.close();
    }
}