package Array_2D;
import java.util.Scanner;
public class Symmetry{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of rows");
        int row=sc.nextInt();
        System.out.println("Enter no. of rows");
        int col=sc.nextInt();
        int[][] matrix=new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
System.out.println();

boolean equal;
if(row==col){
    equal=true;
    for(int i=0;i<row;i++){
         for(int j=0;j<col;j++){
            if(matrix[i][j]!=matrix[j][i]){
                 equal=false;

            }
        }
    }



if(equal==true){
    System.out.println("Symmetric");
}
else{
    System.out.println("Not Symmetric");
}
}

else{
    System.out.println("Nope");
}
    }
}

   

           
