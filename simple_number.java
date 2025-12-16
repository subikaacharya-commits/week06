import java.util.Scanner;


/**
 * Write a description of class simple_numbers here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class simple_number

{
    public static void main(String[] args) {

        // Static array (given values)
        int[] scores = {10, 20, 30, 40, 50};

        System.out.println("Static Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }

        // Compute sum
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        System.out.println("Sum: " + sum);

        // Compute average
        double avg = sum / (double) scores.length;
        System.out.println("Average: " + avg);

        // Highest & lowest
        int highest = scores[0];
        int lowest = scores[0];

        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        } 
        //Now dynamic part
        Scanner sc= new Scanner(System.in);
        System.out.print("\nEnter number of subjects: ");
        int n = sc.nextInt();

        int[] newScores = new int[n];
        // Read scores dynamically
        for (int i = 0; i < n; i++) {
            System.out.print("Enter score for subject " + (i + 1) + ": ");
            newScores[i] = sc.nextInt();
        }

        // Print updated scores
        System.out.println("\nUpdated Scores:");
        for (int i = 0; i < n; i++) {
            System.out.println(newScores[i]);
        }

        sc.close();
    }
}

