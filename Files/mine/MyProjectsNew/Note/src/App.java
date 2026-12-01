import NotePackage.NoteClass;
public class App {
    public static void main(String[] args) {
        NoteClass.sayHi(4);
        NoteClass ite102 = new NoteClass();
        ite102.countBackwards(10);
        System.out.println("Calling the Factorial Method.." +ite102.factorial(5));
        for (int i = 1; i < 10; i++) {
            System.out.print(" " + NoteClass.fibonnaci(i));
        }
    }
}