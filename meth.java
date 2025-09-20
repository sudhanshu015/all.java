// import java.util.Scanner;

// public class meth {

//   static void patt(int n){
//     for(int i=n;i>=1;i--){
//       for( int j=0;j<i;j++){
//         System.out.print("*");
//       }
//       System.out.println();
//     }
//   }

//   public static void main(String[] args) {
//   Scanner sc=new Scanner(System.in);
//   System.out.println("Enter the number: ");
//   int x= sc.nextInt();
//   patt(x);
// }
// }

// import java.util.Scanner;

// public class meth {
// static int sum(int n){
//     int result =0;
//     for(int i =1;i<=n;i++){
//         result = result+i;
//     }
//     return result;
// }
// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in );
//     System.out.println("enter the number: ");
//     int x= sc.nextInt();
//     System.out.println("the result is : "+ sum(x));
// }
    
// }
//  import java.util.Scanner;

// public class meth {
//  static void sum(int n){
//     int result =0;
//     for(int i =1;i<=n;i++){
//         result = result+i;
//     }
//     System.out.println("the result is :"+result);
// }
// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in );
//     System.out.println("enter the number: ");
//     int x= sc.nextInt();
//    sum(x);
// }
// }

import java.util.Scanner;


public class meth {

     static int fabbi(int n){
        // int n;
       if(n==1){
           return 0;
        }
        else if(n==2){
           return 1;
        }
        else{
            return fabbi(n-1)+fabbi(n-2);
        }
     }
     
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
         

        System.out.println("enter the number : ");
         int x=sc.nextInt();
         int y=sc.nextInt();
         System.out.println("the fabbinaci series is: " + fabbi(x));
         System.out.println("the fabbinaci series is: " + fabbi(y));
          
     }
}
