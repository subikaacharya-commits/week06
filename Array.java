
/**
 * Write a description of class Array here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Array
{
    public static void main() {
    int[] age;//declare an array
    age= new int[5];//construct
    System.out.println(age.length);//finding the length of an array.
    //initializing an array.
    age[0]=10;
    age[1]=20;
    age[2]=30;
    age[3]=40;
    age[4]=50;
    //accessing an individual element
    System.out.println(age[1]);
    //Traversing an array ;in single line 
    int[] agr={10,20,30,40,50};
    
    
    for(int i=0; i< agr.length;i++)//if "i= agr.length-1" ; then "i>=agr.length-1; i--".(reverse )
    {System.out.println(agr[i]);
     }
    
    //matrix 2D array ;
    int [][] matrix;//declaring a 2D array 
     matrix= new int [2][2];//constructing a 2D array
     matrix [0][0]=10;
     matrix[0][1]=20;
     matrix[1][0]=30;
                                                                                                                                                                                                                                                                                                 matrix[1][1]=40;
    //2D array in one line 
     int[][]mat={{1,2,3},{4,5,6,7},{7,8,9,10,11}};
    for(int i=0; i<mat.length;i++)
     {
        for(int j=0;j<mat[i].length;j++)
        { System.out.print(mat[i][j]);
        }
        System.out.println();
}}}