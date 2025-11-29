/*import java.util.Scanner;

public class Arrey {
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in);
        
        System.out.println("Enter the first number");
        int rows = Sc.nextInt();

        System.out.println("Enter the second number");
        int col = Sc.nextInt();
        

        int Arrey[][]= new int[rows][col];

        System.out.println("Enter the elements of the arrey:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("Enter element at [" + i + "][" + j + "]: ");
                Arrey[i][j] = Sc.nextInt();
            }
        }

         for(int i=0; i<rows; i++){
            for(int j=0;j<col;j++){
            System.out.println(Arrey[i][j]+" ");
    }
    System.out.println();

}
    }
}*/


import java.util.*;

public class Arrey{
    public static void main(String[]args){
       /*int[] marks =new int[3];

        marks[0]=90;
        marks[1]=95;
        marks[2]=98;

        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        */
        
       /* int size= sc.nextInt();
        int number[]= new int[size];

        for( int i=0;i>size;i++){
            System.out.println(number[i]);

        }*/

        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int [] [] number= new int[rows][cols];
        
        //input
        for(int i=0; i<rows;i++){
            for(int j=0; j<cols;j++){
                number[i][j]= sc.nextInt();
            }
        }

        for(int i=0; i<rows;i++){
            for(int j=0; j<cols; j++){
                System.out.println(number + " ");
            }
        }


    }
}