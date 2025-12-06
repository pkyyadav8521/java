// public class Arrays {
//     public static void main(String[] args) {
//         int [] marks = new int [3];
//         marks [0] = 98;
//         marks [1] = 96;
//         marks [2] = 89;
//         System.out.println(marks[0]);
//         System.out.println(marks[1]);
//         System.out.println(marks[2]);
//     }
    
// }


// public class Arrays{
//     public static void main(String[] args) {
//         int [] marks = new int [3];
//         marks [0] = 96;
//         marks [1] = 99;
//         marks [2] = 100;
//         for(int i =0 ; i<=3; i++){
//             System.out.println(marks[i]);
//         } 
//     }
// }

// public class Arrays{
//     public static void main(String[] args) {
//         int [] marks = {99,98,100};
//         for(int i = 0 ; i<=3; i++){
//             System.out.println(marks[i]);
//         }
//     }

// import java.util.*;
// public class Arrays {
//     public static void main(String[] args) {
//        Scanner sc = new Scanner (System .in );
//        int size = sc.nextInt();
//        int number [] =  new int [size];
//        for (int i = 0  ; i<=size; i++){
//        System.err.println(number [i]);
//        }
//     }
// }

// import java.util.*;
// public class Arrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         int size = sc.nextInt();
//         int number [] = new int [size];
//         //input
//         for(int i=0; i<=size; i++){
//             number [i] = sc.nextInt(); 
//         }
//         //output
//         for(int i = 0; i<=size; i++){
//         System.out.println(number[i]);
//         }
//     }
// }


import java.util.*;
public class Arrays{
  public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int size = sc.nextInt();
    int number [] = new int [size];

    //input 
    for (int i = 0 ; i<size; i++){
        number [i] = sc.nextInt();
        }
        int x = sc.nextInt();

        //output
        for(int i = 0 ; i<number.length; i++){
            if (number [i] == x){
                System.out.println("x found at index :" + i);
                sc.close();
            }
        }
    }
    
}