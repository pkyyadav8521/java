public class Recursion1 {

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
// }