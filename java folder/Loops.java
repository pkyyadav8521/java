//LOOPS
//FOR LOOPS
//WHILE LOOP 
//DO WHILE LOOP

// public class Loops {
//     public static void main(String[] args) {
//         System.out.println("HELLO YADAVANSHI");
//           System.out.println("HELLO YADAVANSHI");
//             System.out.println("HELLO YADAVANSHI");
//               System.out.println("HELLO YADAVANSHI");
//                 System.out.println("HELLO YADAVANSHI");
//         System.out.println("HELLO YADAVANSHI");
//           System.out.println("HELLO YADAVANSHI");
//             System.out.println("HELLO YADAVANSHI");
//               System.out.println("HELLO YADAVANSHI");
//                 System.out.println("HELLO YADAVANSHI");
//     } 
// }


// public class Loops{
//     public static void main (String [] args){
//         for(int counter =0;counter<5; counter=counter+1){
//             System.out.println(counter);
//         }
//     }
// }


// public class Loops{
//     public static void main (String [] args){
//         for(int counter =0;counter<11; counter ++){
//             System.out.println(counter );
//         }
//     }
// }
 
// FOR LOOPS

// public class Loops{
//     public static void main (String [] args){
//         for(int counter =0;counter<11; counter ++){
//             System.out.print(counter +"  " );
//         }
//     }
// }

//FOR LOOPS

// public class Loops{
//     public static void main(String[] args) {
//         for (int i=0;i<11;i++){
//             System.out.println(i);
//         }
//     }
// }


//WHILE LOOP

// public class Loops {
//     public static void main(String[] args) {
//         int i = 0;
//         while (i < 11) {
//             System.out.println(i);
//             i++; // increment properly
//         }
//     }
// }


// public class Loops{
//     public static void main(String[] args) {
//         int i=0;
//         while(i<11){
//     System.out.println(i);
//     i++;
//         }
//     }
// }

/*

DO {

DO SOMETHING

} WHILE(CONDITION);

*/

// public class Lopps{
//     public static void main(String[] args) {
//         int i=0;
//         do{
//             System.out.println(i);
//             i++;
//         }while(i<11);
//     }
// }

//PRINT THE SUM OF N NATURAL NUMBER.
// import java.util.*;
// public class Loops {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
//     int sum = 0;
//     for(int i = 0;i<=n; i++){
//         sum = sum + i;
//     }
//     System.out.println("sum:"+sum);
//     sc.close();
//     }
// }

//Q print the table of a number input by user.

import java.util.*;
public class Loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int table=1;
        for (int i = 1; i <11 ;i++){
            table=n*i;
             System.out.println( table);
        }
        sc.close();
    }
}