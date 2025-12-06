
//PATTERN

// public class Pattern{
//     public static void main(String []args) {
//         int n=4;
//         int m=5;
//         //OUTER LOOPS
//         for(int i=1;i<=n;i++){
//           //INNNER LOOPS
//             for(int j=1;j<=m;j++){ 
//                 System.out.print("*");    
//             }
//           System.out.println();  
//         }
//     }
// }








//Q2 print the pattern

public class Pattern {
  public static void main(String[] args) {
    int n=4;
    int m=5;
    //outer loop
    for(int i=1;i<=n;i++){
    //inner loops
    for(int j=1;j<=m;j++){
      if( i==1 ||j==1||i==n || j==m){
        System.out.print(" * ");
        }else{
         System.out.print("   ");
        }
      }
         System.out.println( );
    }
  }
}






//Q3 PRINT THE PATTERN HALP PYRAMID

// public class Pattern {
//   public static void main(String[] args) {
//     int n=4;
//     //outer loops
//     for(int i=1;i<=n;i++){
//       //inner loops
//       for(int j=1; j<=i; j++){
//         System.out.print("*");
//       }
//       System.out.println();
//     }
//   }
// }

//Q4 print the pattern 

// public class Pattern {
//   public static void main(String[] args) {
//     int n=4;
//     //outer loops
//     for(int i=n; i>=1; i--){
//       //Inner loops
//       for(int j=1;j<=i;j++){
//         System.out.print("*");
//       }
//       System.out.println();
//     }
//   }
// }

//Q5 PRINT THE PATTERN 

// public class Pattern{
//   public static void main(String[] args) {
//     int n=5;
//     //outer loops
//     for(int i=1;i<=n;i++){
//       //outer loops
//       for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//       }
//       for(int j=1;j<=i;j++){
//       System.out.print("*");
//       }
//       System.out.println();
//     }
//   }
// }

//Q6 print the pattern.

// public class Pattern{
//   public static void main(String[] args) {
//     int n=5;
//     //outer loops
//     for(int i=1;i<=n;i++){
//       // inner loops 
//     for(int j=1;j<=i;j++){
//       System.out.print(j+" ");
//     }
//     System.out.println();
//     }
//   }
// }

//Q7 print the pattern 
// public class Pattern{
//   public static void main(String[] args) {
//     int n=5;
//     //inner loops
//     for(int i=0;i<=n;i++){
//       //outer loops
//       for(int j=1;j<=i;j++){
//         System.out.print("");
//       }
//       for(int j=1;j<=n-i;j++){
//       System.out.print(j+" ");
//       }
//       System.out.println();
//     }
//   }
// }

//Q8 print the pattern .

// public class Pattern {
//   public static void main(String [] args){
//     int n=5;
//     int number=1;
//     //outer loops
//     for(int i=1;i<=n;i++){
//       //inner loops
//       for(int j = 1 ; j <= i; j++){
//       System.out.print(number+" ");
//        number ++;
//       }
//       System.out.println();
//     }
//   } 
// }

//Q9 print the  pattern 

// public class  Pattern {
//   public static void main(String[] args) {
//     int n=5;
//     //outer loops
//     for(int i=1;i<=n;i++){
//       //inner loops
//       for(int j=1;j<=i;j++){
//        int sum=i+j;
//         if(sum % 2 == 0){
//           System.out.print("1 ");
//         }else{
//           System.out.print("0 ");
//         }
//       }
//           System.out.println();
      
//     }
//   }
// }