package Array_2D;
import java.util.Scanner;
public class matrix{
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




int[][] transpose=new int[col][row];
for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                transpose[i][j]=matrix[j][i];
            }
}
for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
int max=0;
for(int i=0;i<row;i++){
    for(int j=0;j<col;j++){
        if(matrix[i][j]>max){
            max=matrix[i][j];
        }
}
    }
System.out.println(max);
}
}