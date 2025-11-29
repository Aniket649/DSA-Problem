import java.util.*;

public class Arrey2 {
    public static void main(String[]args){
        Scanner Sc= new Scanner (System.in);

        System.out.println("Enetr the number of row");
        int rows= Sc.nextInt();

        System.out.println("Enter the Number col");
        int col=Sc.nextInt();   
                                                                                                                                                                                                    
 
        int Arrey[][]=new int[rows][col];

        System.out.println("Enter the Elements of Arrey");
         for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
                System.out.println("["+i+"] ["+j+"]");
                Arrey[i][j]=Sc.nextInt();
            }
         }
        

    }
}