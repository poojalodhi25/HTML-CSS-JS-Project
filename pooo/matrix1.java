
import java.util.Scanner;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class matrix1 {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println( "enter number of rows");
    int rows=sc.nextInt();
    System.out.println("enter number of col");
    int col=sc.nextInt();
    int[][]matrix=new int[rows][col];
    System.out.println("enter element");
    for(int i=0; i<rows; i++)
    {
        for(int j=0; j<col; j++){
            matrix[i][j]=sc.nextInt();
                }
    }
    System.out.println("matrix is");
    for(int i=0; i<rows;i++){
        for(int j=0; j<col; j++){
            System.out.println(matrix[i][j]+" ");
        }
        System.out.println(" ");
    }


}
}