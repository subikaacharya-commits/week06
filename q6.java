
/**
 * Write a description of class q6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q6
{    public static void main(String[] args) {
        int[][] marks = {
            {80, 75},  
            {90, 85}
        };
        System.out.println("------ Marks Table ------");
        System.out.println("Student\tNepali\tEnglish");
        for (int i = 0; i < 2; i++) {
            System.out.print("S" + (i + 1) + "\t");
            for (int j = 0; j < 2; j++) {
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("\n------ Total Marks ------");
        for (int i = 0; i < 2; i++) {
            int total = 0;
            for (int j = 0; j < 2; j++) {
                total += marks[i][j];
            }
            System.out.println("Total marks " + (i + 1) + ": " + total);
        }
    }
}