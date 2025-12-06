// import java.util.*;
// public class firstfile {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         System.out.print("enter the value of a:");
//         int b = sc.nextInt();
//         System.out.print("enter the value of b:");
//         int a = sc.nextInt();
//         System.out.print("enter the value of c:");
//         int c = sc.nextInt();

//         if (a>b && a>c){
//             System.out.println("a is greater");
//         }else if (b>a && b>c){
//             System.out.println("b is greater");
//         }else if (c>b && c>a){
//             System.out.println("c is greater");
//         }else if ( a==b &&a==c&&c==b){
//             System.out.println("equal");
            
//         }
//         sc.close();
//     }
    
// }

// import java.util.Scanner;
// public class firstfile{ 
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         int a= sc.nextInt();
//         for(int i=1;i<=10;i++){ 
//             System.out.println(a*i);
//         }
//     }
// }


// import java.util.*;
// public class firstfile{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         int a = sc.nextInt();
//         int factorial =1;

//         for(int i = a; i>0; i--){
//            factorial = factorial * i;  
          
//         }
//           System.out.println(factorial);
//     }

// }


public class firstfile {
    public static void main(String[] args) {
        int [] arr =  {1, 2, 3 , 4, 5};
        System.out.println("print the reverse:");
        for(int i = arr.length -1 ; i>=0; i--){
            System.out.println(arr[i]);
        }

    }
}

