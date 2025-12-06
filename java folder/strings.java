// public class strings {
//     public static void main(String[] args) {
//         String name= "Pawan yadav";
//         System.out.println(name);
//     }
    
// }



// import java.util.*;
// public class strings{
//     public static void main(String[] args) {
//         Scanner sc= new Scanner (System.in);
//         String name = sc.nextLine();
//         System.out.println(name);
//     }
// }

// public class strings {
//     public static void main(String[] args) {
//         String firstName="Pawan";
//         String lastName="Yadav";
//         String fullName=firstName + "@" +lastName;
//         System.out.println(fullName.length());
//     }
// }

// public class strings {
//     public static void main(String[] args) {
//         String firstName="Pawan";
//         String lastName="Yadav";
//         String fullName=firstName + "@" +lastName;
//         System.out.println(fullName.length());
//         for(int i=0; i<fullName.length(); i++){
//           System.out.println(fullName.charAt(i));
//         }
//     }
// }



// compare the string 

// public class strings {
//   public static void main(String[] args) {
//     String name1 = "Pawan";
//     String name2 = "Pawan1";

//     if (name1.compareTo(name2) == 0){
//       System.out.println("String are equal:");
//     }else{
//       System.out.println("String are not equal:");
//     }   

//   }
// }


//compare the string but this is wrong some condition 

// public class strings {
//   public static void main(String[] args) {
//     String name1 = "Pawan";
//     String name2 = "Pawan1";
//     if (name1==name2){
//       System.out.println("String are equal");

//     }else{
//       System.out.println("String are not equal");
//     }
//   }
// }


//how to create new string and compare

// public class strings {
//   public static void main(String[] args) {
//     String name1 = "Pawan";
//     String name2 = "Pawan1";
//     if (new String (name1)==new String (name2)){
//       System.out.println("String are equal");

//     }else{
//       System.out.println("String are not equal");
//     }
//   }
// }



// public class strings {
//   public static void main(String[] args) {
//     String sentence = "My name is Pawan yadav";
//     String name = sentence.substring (11,16);
//     System.out.println(name);
//   }
// }

//****************************  stringBuilder ******************************

// public class strings {
//   public static void main(String[] args) {
//     StringBuilder sb = new StringBuilder("Pawan");
//     System.out.println(sb);
//   }
// }


//replace the string 

public class strings {
  public static void main(String[] args) {
    StringBuilder sb = new StringBuilder("Pawan");
    System.out.println(sb);
    // char at index 0
    System.out.println(sb.charAt(0));

    //set char at index 0
    sb.setCharAt(0, 'R');
    System.out.println(sb);
  }
}


// insert the string 

// public class strings {
//   public static void main (String args []){
//     StringBuilder sb = new StringBuilder("Pawan");
//        System.out.println(sb);
//        //insert
//        sb.insert(0's');
//        System.out.println(sb);

//   }
// }

// delete the string latter

// public class strings {
//   public static void main(String[] args) {
//     StringBuilder sb = new StringBuilder("Pawaan");
//        System.out.println(sb);

//        //delete the string latter 
//        sb.delete(4, 5);
//        System.out.println(sb);
//   }
// }

// merge the latter 

// public class strings {
//   public static void main(String[] args) {
//     StringBuilder sb = new StringBuilder("H");
//     sb.append("e");
//      sb.append("l");
//       sb.append("l");
//        sb.append("o");
//        System.out.println(sb.length());
//   }
// }

// //reverse the string 

// public class strings {
//   public static void main(String[] args) {
//     StringBuilder sb = new StringBuilder("Hello");

//     for (int i=0; i<sb.length()/2;i++){
      
//       int front = i;
//       int back = sb.length()  -1-i;

//        char frontChar = sb.charAt(front);
//        char backChar = sb.charAt(back);

//        sb.setCharAt(front, backChar);
//        sb.setCharAt(back,frontChar);
//     }
//     System.out.println(sb);
//   }
// }