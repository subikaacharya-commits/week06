
/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{ public static void main(String[] args) {
        String[][] seats = new String[2][3];
        seats[0][0] = "Alice";
        seats[0][1] = "Bob";
        seats[0][2] = "Charlie";
        System.out.println("Seating Chart:");
        for(int i = 0; i < seats.length; i++){
            for(int j = 0; j < seats[i].length; j++){
                if(seats[i][j] == null || seats[i][j].isEmpty()){
                    System.out.print("[empty]\t");
                } else {
                    System.out.print("[" + seats[i][j] + "]\t");
                }
            }
            System.out.println();
        }
    }
}