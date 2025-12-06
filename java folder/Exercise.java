//import java.util.*;
// public class Exercise {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.print("Enter the Radius=");
//         int Radius=sc.nextInt();
//         float pi=3.14f ; 
//         System.out.println("Area of circle=" + (3.14*Radius*Radius)); 
//         sc.close();  
//     }
// }

// import java.util.*;
// public class Exercise{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         System.out.print("Enter the number=");
//         int n = sc.nextInt();

//          System.out.println(n*1);
//           System.out.println(n*2);
//            System.out.println(n*3);
//             System.out.println(n*5);
//               System.out.println(n*6);
//              System.out.println(n*7);
//             System.out.println(n*8);
//            System.out.println(n*9);
//           System.out.println(n*10);
//     }
// }

/*. 
Make a Calculator. Take 2 numbers (a & b) from the user and an 
operation as follows :  
1 : + (Addition) a + b 
● 2 : - (Subtraction) a - b 
● 3 : * (Multiplication) a * b 
● 4 : / (Division) a / b 
● 5 : % (Modulo or remainder) a % b 
Calculate the result according to the operation given and 
display it to the user.  */



// import java.util.*;
// public class Exercise{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter the value of (A):");
//         int A=sc.nextInt();
//         System.out.print("Enter the value of (B):");
//         int B= sc.nextInt();

//         System.out.println("operatin");
//         System.out.println(" 1 : a + b ");
//         System.out.println(" 2 :  a - b ");
//         System.out.println(" 3 :  a * b ");
//         System.out.println(" 4 : a / b ");
//         System.out.println(" 5 : a % b ");
//         System.out.print("Inter your choice ?");

//         int choice = sc.nextInt();
//         int result;

//         switch(choice){

//             case 1 :
//             result = A+B;
//             System.out.println("Calculate=" + result);
//             break;
//              case 2 :
//             result = A-B;
//             System.out.println("Calculate=" + result);
//             break;
//              case 3 :
//             result = A*B;
//             System.out.println("Calculate=" + result);
//             break;
//              case 4 :
//              if(B !=0){
//             System.out.println("Calculate=" +( A / B));
//              }else{
//             System.out.println("invlaid");    
//              }
//             break;
//             case 5 :
//             if(B !=0){
//             System.out.println("Calculate=" +  (A%B));
//             }else{
//             System.out.println("Invalid");
//             break;
//             }
//             default :
//             System.out.println("Enter the invalid digit ?");
//         }

//             sc.close();
//     }
// }


import java.util.*;
public class Exercise{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the months number:");
        int Months= sc.nextInt();
        
        switch(Months){
            case 1 :
            System.out.println("JANUARY");
            break;
             case 2 :
            System.out.println("FEBRUARY");
            break;
             case 3 :
            System.out.println("MARCH");
            break;
             case 4 :
            System.out.println("APRIL");
            break;
             case 5 :
            System.out.println("MAY");
            break;
             case 6 :
            System.out.println("JUNE");
            break;
             case 7 :
            System.out.println("JULY");
            break;
             case 8 :
            System.out.println("AUGUST");
            break;
             case 9 :
            System.out.println("SEPTEMBER");
            break;
             case 10 :
            System.out.println("OCTOBER");
            break;
             case 11 :
            System.out.println("NOVEMBER");
            break;
             case 12 :
            System.out.println("DECEMBER");
            break;
            default :
            System.out.print("Enter invalid number!");
        }
        sc.close();
    }
}
