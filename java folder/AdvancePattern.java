// public class AdvancePattern {
//     public static void main(String[] args) {
//         int n=5;
//        //upper half
//        for (int i=1;i<=n;i++){
//         //first part
//         for(int j=1;j<=i;j++){
//         System.out.print("*");
//        }
//         //space
//         int space =2*(n-i);
//         for(int j=1;j<=space;j++){
//             System.out.print(" ");
//        }
//         for(int j=1;j<=i;j++){
//             System.out.print("*");
//        }
//         System.out.println();
//        }
    
//     //lower halp
//            for (int i=n;i>=1;i--){
//         //first part
//         for(int j=1;j<=i;j++){
//         System.out.print("*");
//        }
//         //space
//         int space =2*(n-i);
//         for(int j=1;j<=space;j++){
//             System.out.print(" ");
//        }
//         for(int j=1;j<=i;j++){
//             System.out.print("*");
//        }
//         System.out.println();
//        }
//     }
// }


// public class AdvancePattern {
//   public static void main(String[] args) {
//     int n=5;
//     //outer
//     for(int i=1;i<=n;i++){
//         //space
//         for(int j=1;j<=n-i;j++){
//        System.out.print(" ");
//         }
//         //stars
//         for(int j=1;j<=5;j++){
// System.out.print("*");
//         }
//       System.out.println();
//     }
//   }   
// }

//Q 13 

//public class AdvancePattern {
// public static void main(String[] args) {
//   int n=5;
//   //outer loops
//   for(int i=1;i<=n;i++){
//     //
//     for(int j=1;j<=n-i;j++){
//       System.out.print(" ");
//     }
//     //number -> print row number ,row number times
//     for(int j=1;j<=i;j++){
//       System.out.print(i + " ");
//     }
//     System.out.println();
//   }
// }
// }

//Q print the pattern palindrimic pattern

// public class AdvancePattern {
//   public static void main(String [] args){
//     int n=5;
//     //outter
//     for(int i=1; i<=n; i++){
//     //space 
//     for (int j=1 ; j<=n-i ; j++){
//       System.out.print(" ");

//     }
//       //first halp number
//       for(int j=i;j>=1;j--){
//         System.out.print(j);
//       }

//       //second half number
//       for (int j=2;j<=i;j++){
//         System.out.print(j);
//       }
//       System.out.println();
//     }
//   }
// }


//print the pattern diaond

public class AdvancePattern{
  public static void main(String[] args) {
    int n=4;
    //outer loops
    for(int i=1;i<=n;i++){
    //space
    for(int j=1;j<=n-i;j++){
     System.out.print(" ");  
    }
    //star
    for(int j=1;j<=2*i-1;j++){
      System.out.print("*");
    }
   System.out.println();
  }

    //lower halp
    for(int i=n;i>=1;i--){
    //space
    for(int j=1;j<=n-i;j++){
     System.out.print(" ");  
    }

    //star
    for(int j=1;j<=2*i-1;j++){
      System.out.print("*");
    }
      System.out.println();
    }
    
  }
}
