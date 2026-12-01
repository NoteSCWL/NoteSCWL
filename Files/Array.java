import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // declare and create the array
        int[][][] num = {{{10, 20}, 
                          {30,40}},
                          {{50,60},
                          {70,80}}};

        for (int l = 0; l < num.length; l++) {
            System.out.println("Layer " + (l + 1));
            for (int r = 0; r < num[l].length; r++) {
                for (int c = 0; c < num[l][r].length; c++) {
                    System.out.print(" " + num[l][r][c]);
                }
                System.out.println();
            }
        }
        sc.close();
    }
}