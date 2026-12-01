import java.util.Scanner;
public class SETBNew {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input section amount: ");
        int sectionamt = sc.nextInt();

        int[][][] grades = new int[sectionamt][2][3];
        String[] subject = {"Java", "Database", "Networking"};
        double average = 0, sectionTotal = 0;
        for (int section = 0; section < grades.length; section++) {
            System.out.println("\nSECTION " + (section + 1));
            System.out.println("--------------------------");
            for (int student = 0; student < grades[section].length; student++) {
                int studentTotal = 0;
                System.out.println("Student " + (student + 1) +":" );
                for (int grade = 0; grade < grades[section][student].length; grade++) {
                    System.out.printf("%-15s:", subject[grade]);
                    grades[section][student][grade] = sc.nextInt();
                    studentTotal += grades[section][student][grade];
                    average = studentTotal / (double) grades[section][student].length;
                }
                System.out.printf("Average: %.2f", average);
                System.out.println();
                if (average >= 90 && average <= 100) {
                    System.out.print("A");
                } else if (average >= 80 && average <= 89) {
                    System.out.print("B");
                } else if (average >= 60 && average <= 79) {
                    System.out.print("C");
                } else if (average >= 0 && average <= 59) {
                    System.out.print("D");
                }
                System.out.println();
            }
            sectionTotal += average;
            double sectionAverage = sectionTotal/grades.length;
            System.out.println("===============================");
            System.out.printf("Section Average: %.2f%n", sectionAverage
            );
        }
        sc.close();
    }
}

/*SET B
Modify the Code to include the ff: requirements
1. Prompt the USER to input How many sections to encode in the program
   Note: The size of the first dimension (section) is dependent on the user input 
3. Display the ff: Summary report apart from the student and section average
   3.1 Display the Student letter grade base on the ff: conditions using the average grade
	    'A' - 90-100 
		'B' - 80-89  
		'C' - 60-79  
		'D' - below 59
 4. Submit the pdf file of your updated code and sample screenshot of output
     in openlearn - see announcement page for the submission link
 */
