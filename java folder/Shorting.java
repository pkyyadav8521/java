// //Boubble Shorting 
// //Selection  ''
// //Insertion 

// //********Code of Boubble short**********

// public class Shorting {
//     public static void printArray(int arr []){
//         for (int i=0 ; i<arr.length; i++){
//             System.out.print(arr [i] + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int arr [] = {7,8,3,1,2};
//         //bubble sort
//         for(int i=0 ; i<arr.length-1 ; i++ ){
//             for (int j=0 ; j<arr.length-i-1; j++){
              
//                 if (arr [j] > arr [j+1]){

//                     //swap
//                     int tem = arr[j];
//                     arr[j] = arr[j+1];
//                     arr[j+1] = tem;
//                 }
//             }
//         }
//         printArray(arr);
//     }
// }

//**********************************SELECTION ****************************
// public class Shorting {
//     public static void printArray(int arr []){
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i] +" ");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         int arr[] = {7,8,3,1,2};
//            //selectoin short
//         for (int i=0; i<arr.length-1; i++){
//             int number=i;
//             for(int j=i+1; j<arr.length;j++){
//                 if(arr[number] > arr[j]){
//                     number = j;
//                 }
//             }
//             int tem = arr[number];
//             arr[number] = arr[i];
//             arr[i] = tem;
//         }
//         printArray(arr);
//     }
// }

public class Shorting {
    public static void printArray(int arr[] ){
      for(int i=0; i<arr.length; i++ ){
        System.out.print(arr[i] + " ");
      }
      System.out.println();
    }
    public static void main (String [] args){
        int arr[] = {7,8,3,1,2};

        //insertion short
        for (int i=1;i<arr.length;i++){
            int current = arr[i];
            int j= i-1;
            while (j>=0 && current < arr[j]){
                arr[j+1] = arr[j];
                j--;
            }
            //placement
            arr[j+1]= current;

        }
        printArray(arr);
    }
}