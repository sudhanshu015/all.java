// public class arrays {
//    public static void main(String[] args) {
//     int marks []= new int[5];

//     marks[0] = 76;
//     marks[1] = 75;
//     marks[2] = 78;
//     marks[3] = 73;
//     marks[4] = 71;
//     System.out.println(marks[2]);
//    }
// }

// public class arrays {
  
//    public static void main(String[] args) {
//       int marks []={95,85,47,75,65};
//       System.out.println(marks.length);
//       String[]student = {"sudhanshu","pravin","anshu","akash"};
//       System.out.println(student.length);
//       System.out.println(student[2]);

//       for(int i=0;i<marks.length;i++){
//       System.out.println(marks[i]);
//       System.out.println("\n");
//       }


//       for(int element:marks){
//          System.out.println(element);
//       }
//    }
   
// }
// public class arrays {

//     public static void main(String[] args) {
//         int flate [][]=new int[2][3];
//         flate[0][0]=101;
//         flate[0][1]=102;
//         flate[0][2]=103;
//         flate[1][0]=201;
//         flate[1][1]=202;
//         flate[1][2]=203;
//         int j;
//         for(int i=0;i<flate.length;i++){
//             for( j=0;j<flate[i].length;j++){
//             System.out.print(flate[i][j]);
//             System.out.print(" ");
//         }
//         System.out.println("");

//     }
// }
// }

// public class arrays {
//   
    // public static void main(String[] args) {
        // float[]marks={ 75.4f, 75.9f,56.4f,65.2f,100f};
        // float sum= 0;
    //   
    //    for(float element: marks){
        // sum = sum + element; 
    //   
    // }
    // System.out.printf(" the value of sum is: "+sum);
// }
// }
/*public class arrays {

    public static void main(String[] args) {
        float []marks= {78.5f,85.5f,54.5f,65.5f,91.5f};
        float sum =0;
        for(float element: marks){
            sum = sum + element;
        }
        System.out.println(" the value of avarage marks: "+sum/marks.length);
        // System.out.println(sum/marks.length);
    }  
}
*/

/*import java.util.Scanner;

public class arrays {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,j;
        System.out.println(" Enter the daimetion of matrix: ");
        int row= sc.nextInt();
        System.out.println(" Element of colum");
        int colos= sc.nextInt();
        
        int [][]a=new int[row][colos];
        int [][]b = new int[row][colos];
        int [][] sum= new int[row][colos];

        System.out.println("Element for first matrix:");
        for(i=0;i<row;i++){
            for(j=0;j<colos;j++){
                a[i][j]=sc.nextInt();
            }
        }
        // for second matrix
       System.out.println("Element for first matrix:");
        for(i=0;i<row;i++){
            for(j=0;j<colos;j++){
                b[i][j]=sc.nextInt();
            }

    } 
    // for sum of matrix
     System.out.println("Element for first matrix:");
        for(i=0;i<row;i++){
            for(j=0;j<colos;j++){
                sum[i][j]=a[i][j]+b[i][j];
            }

    } 

    System.out.println("result of matrix");
    for(i=0;i<row;i++){
            for(j=0;j<colos;j++){
        System.out.print(sum[i][j]+" ");    
        
            }
        System.out.println("");

        }    
}
}
*/
/*public class arrays {

    public static void main(String[] args) {
        int[]arr ={1,2,3,4,5,6,7,8,9};
        int l = arr.length;
        int n= Math.floorDiv(l, 2);
        int temp;
        for( int i=0;i<n;i++){
             temp= arr[i];
             arr[i]=arr[l-i-1];
             arr[l-i-1]=temp;
        }
        for(int element: arr){
            System.out.println(element);
        }
    }
}
  */

   /*public class arrays {
  
    public static void main(String[] args) {
        int max = 0;
        int [ ]arr = { 1,52,455,23,48,79};
        for( int element: arr){
            if(max<element){
                max= element;
            }
        }
        System.out.println("the maximum number is :");
        System.out.println(max);
    }
  }
  */
/* public class arrays {
  
    public static void main(String[] args) {
        int min= Interger.MIN_VALUE;
        int [ ]arr = { 1,52,455,23,48,79};
        for( int element: arr){
            if(element<min){
                element=min;
            }
        }
        System.out.println("the minimum number is :");
        System.out.println(min);
    }
  }
*/
