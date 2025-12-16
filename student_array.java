import java.util.Scanner;

/**
 * Write a description of class student_array here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class student_array
{ public static void main (String []args){ 
        String[] students = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};
        System.out.println("All student names:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
        System.out.println("\nName at index 2: " + students[2]);
        students[4] = "Subika";
        System.out.println("Updated name at index 4: " + students[4]);

        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a new name to update index 1: ");
        String newName = sc.nextLine();

        students[1] = newName;
        System.out.println("\nUpdated student list:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        sc.close();
    }
}
