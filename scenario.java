
/**
 * Write a description of class scenario here.
 *
 * @author (Subika)
 * @version (v1.0)
 */
public class scenario
{
    public static void main(String[] args) {

        String[] categories = {"Fiction", "Nepali"};

        String[][] books = {
            {"Harry Potter"},
            {"Seto Dharti"}
        };

        double[][] prices = {
            {850.0},
            {675.0}
        };

        // Printing details
        for (int i = 0; i < categories.length; i++) {
            System.out.println("Category: " + categories[i]);

            for (int j = 0; j < books[i].length; j++) {

                if (books[i][j] != null) {   // null check
                    System.out.println("Title: " + books[i][j]);
                    System.out.printf("Price: %.2f%n", prices[i][j]);
                }
            }
            System.out.println();
        }
    }
}


     