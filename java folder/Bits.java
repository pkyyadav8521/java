//***************************GET BIT******************
// public class Bits {
//     public static void main(String[] args) {
//         int n=5;
//         int position = 3;
//         int bitMask = 1<<position;
//         if((bitMask & n) == 0){
//             System.out.println("Bitwise is zero");
//         }else{
//             System.out.println("Bitwise is one:");
//         }
//     }
    
// }

//****************************Set bit************************************* 

// public class Bits {
//     public static void main (String args []){
//         int n=5;
//         int pos=1;
//         int bitMask = 1<<pos;
//         int newNumber = bitMask | n;
//         System.err.println(newNumber);
//     }
// }
//**********************clear bit************************ 
// public class Bits {
//     public static void main(String[] args) {
//         int n = 5;
//         int pos = 2;
//         int bitMask = 1<<pos;
//         int notBitMask = ~(bitMask);

//         int newNumber = notBitMask & n;
//         System.out.println(newNumber); 
//     }
// }


//****************************update********************************
import java.util.*;
public class Bits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //operation = 1 -> set & operation = 0 -> clear
           int operation = sc.nextInt();
           int n = 5;
           int pos = 1;
           int bitMask = 1<<pos;
           if (operation==1){
            int newNumber= bitMask | n;
            System.err.println(newNumber);
           }else{
            int newBitmask = ~(bitMask);
            int newNumber  = newBitmask & n;
            System.out.println(newNumber);
           }

    }
}