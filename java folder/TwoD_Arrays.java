// import java.util.*; 
// public class TwoD_Arrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
        
//         int rows = sc.nextInt();
//         int coloums = sc.nextInt();

//         int [] [] matrix = new int[rows][coloums];
        
//         //input 
//         //rows
//         for(int i=0 ; i<rows; i++){
//             //coloums
//             for(int j=0; j<coloums; j++){
//                 matrix [i][j] =sc.nextInt();
//             }
//         }
//         //output
//             for(int i=0 ; i<rows; i++){
//             for(int j=0; j<coloums; j++){
//                 System.out.print(matrix[i][j] + "  ");
//             }
//             System.out.println();
//         }
//         sc.close();
//     } 
// }
        
   
//Q take a matrix as input from the user . Search for a given number x 
// and print the indices at which it occurs.

import java.util.*;
public class TwoD_Arrays{
    public static void main(String[] args) {
        Scanner sc = new Scanner  (System.in);
        int rows = sc.nextInt();
        int  coloums = sc.nextInt();
        int matrix [] [] = new int [rows] [coloums];

        //input
        //rows
        for(int i=0; i<rows; i++){
            //coloums
            for(int j=0; j<coloums; j++){
                matrix [i][j]=sc.nextInt();
            }
        
        }int x = sc.nextInt();
         
        //output
        for(int i=0; i<rows; i++){
            for(int j=0;j<coloums; j++){
              if (matrix [i][j] == x){
                System.out.print("x found at location(" +i + "," + j + ")");
              }
              sc.close();
            }
        }

    }
}