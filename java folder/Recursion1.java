//Recursion class1 

//print the numbers from 5 to 1 . 

public class Recursion1{
    public static void printNumb(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printNumb(n-1);
    }
    public static void main (String args []){
        int n=5;
        printNumb(n);

    }
}

//Q print the number 1 to 5.

// public class Recursion1{
//     public static void printNumb( int n){
//         if(n==6){
//             return;
//         }
//         System.out.println(n);
//         printNumb(n+1);
//     } 
//     public static void main (String args []){
//         int n=1;
//       printNumb(n);
//     }
// }

//print the table of the number 
// public class Recursion1{
//     public static void printTable(int n, int i){
//         if (n>10){
//             return;
//         }
//         System.out.println(n +"x" +i +"=" +(n*i));
//         printTable(n,i+1);
//     } 
//     public static void main (String args){
//         int n=5;
//     printTable(n,1);
//     }
// }\

//print the sum of  n natural number
// public class Recursion1 {
//     public static void printSum(int n, int i, int sum){
//         if(n==i){
//             sum += i;
//             System.out.println(sum);
//             return;
//         }
//         sum +=i;
//         printSum(n , i+1 , sum);

//     }
//     public static void main (String args []){
//      printSum(7,1,0);
//     }

//}

//print the sum of n natural with display number
// public class Recursion1{
//     public static void printSum( int i , int n , int sum){
//         if (n==i){
//          sum +=i;
//          System.out.println(sum);
//          return;
//         }
//         sum +=i;
//         printSum(i+1, n, sum );
//         System.out.println(i);
//     }
//     public static void main(String[] args) {
//       printSum(1, 8,0);  
//     }
// }


//calculate the factorial of the n number 
// public class Recursion1 {
//     public static int calculateFact(int n){
//         if (n==1 || n==0){ //base class 
//             return 1;
//         }
//         int fact1 = calculateFact(n-1); //call the function 
//         int fact = n* fact1;  //kaam
//         return fact;
//     }
//    public static void main(String[] args) {
//     int n=5;
//     int ans = calculateFact(n);
//     System.out.println(ans);
//    }
// }

//print the fibonacci sequence till nth term.

// public class Recursion1{
//     public static void calculateFib(int a , int b , int n){
//         if(n==0){   //Base 
//             return;
//         }
//         int c = a+b; //kaam
//         System.out.println(c);
//         calculateFib(b,c,n-1);    //call
//     }
//     public static void main (String args []){
//         int a=0;
//         int b=1;
//         System.out.println(a);
//         System.out.println(b);
//         int n = 10;
//         calculateFib(a , b , n-2);

//     }
// }

// calculate x to the power n (stack height =n).
// public class Recursion1{
//     public static int calculatePower(int x , int n){
//         if(n==0){           //Base class 1
//             return 1;
//         }
//         if(n==0){             //Base class 2 
//             return 0;
//         }
//         int power1= calculatePower(x , n-1);          //kaam 
//         int power=x*power1;
//         return power;
//     }
//     public static void main (String args []){
//         int x=2, n=5;
//         int ans= calculatePower(x , n);          //print the value
//         System.out.println(ans);

//     }
// }

//q 
// public class Recursion1 {

//     public static int calLogPow(int x, int n) {
//         // Base case
//         if (n == 0) {
//             return 1;
//         }
//         if(n==0){
//             return 0;
//         }

//         // Recursive call (log n)
//         int halfPower = calLogPow(x, n / 2);

//         // If n is even
//         if (n % 2 == 0) {
//             return halfPower * halfPower;
//         }
//         // If n is odd
//         else {
//             return x * halfPower * halfPower;
//         }
//     }

//     public static void main(String[] args) {
//         int x = 2, n = 5;
//         int ans = calLogPow(x, n);
//         System.out.println(ans);   // Output: 32
//     }

