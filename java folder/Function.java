//FUNCTION//
//Q PRINT A GIVEN NAME IN A FUNCTION

// import java.util.*;
// public class Function{
//     public static void printMyName(String name){
//     System.out.print(name);
//     return ;
//     }
//     public static void main(String[] args) {
//         Scanner sc= new Scanner (System.in);
//         String name=sc.nextLine();
//         printMyName(name);
//         sc.close();
//     }
// }

//MAKE A FUNCTION TO ADD TO 2 NUMBER AND RETURN THE SUM.
// import java.util.*;
// public class Function{
//     public static int printSum(int a,int b){
//         int sum=a+b;
//         return sum;
//     }
//         public static void main (String [] args){
//         Scanner sc = new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int Sum=printSum(a,b);
//         System.out.println(Sum);
//         }
//     }

//Q make a function to multiply 2 number and retun the product

// import java.util.*;
// public class Function {
//     public static int calculateMultiply( int a, int b){
//        int Multiply= a*b;
// return Multiply;
//     }
// public static void main (String [] args){
// Scanner sc=new Scanner(System.in);
// int a=sc.nextInt();
// int b=sc.nextInt();
// int Multiply = calculateMultiply(  a, b);
// System.out.println("PRODUCT OF TWO NUMBER:"+Multiply);
// sc.close();
//     }
// }

//Q FIND THE FACTORIAL OF A NUMBER.
// import java.util.*;
// public class Function{
//     public static void calFactorial(int n){
//        //loop
//        if(n<0){
//         System.out.println("invalid number");
//         return;
//        }
//        int Factorial =1;
//        for(int i=n;i>=1;i--){
//         Factorial=Factorial*i;
//        }
//        System.out.println("Factorial::"+Factorial);
//        return;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         int n=sc.nextInt();
//         calFactorial( n);
//         sc.close();
//     } 
// }


// import java.util.*;
// public class Function{
//     public static void printMyname(String name){
//         System.out.println(name);
//     }
//     public static void main(String[] args) {
//       Scanner sc = new Scanner (System.in);
//       String name = sc.nextLine();  
//       printMyname(name);
//     }
// }
import java.util.*;
public class Function{
    public static int claculatSum(int a ,int b){
        int sum = a+b;
        return sum;
    }
    public static void main (String [] args){
        Scanner sc = new Scanner (System .in);
        System.out.print("Enter the value of a");
        int a = sc.nextInt();
        System.out.print("enter the value of b");
        int b = sc.nextInt();
        int sum=claculatSum(a, b);
        System.out.println(sum);
        sc.close();
    }
} 
