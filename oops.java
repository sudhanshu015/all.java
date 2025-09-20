
//   class employee{
//     int id;
//     String name;
//     String mom;
//     String dad;
//     public void printdetails(){
//         System.out.println("my id is: "+id);
//         System.out.println("my name is :"+name);
//         System.out.println("my father name is: "+mom);
//         System.out.println("my mother name is :"+dad);
//     }
//  }
//  public class oops {
//  public static void main(String[] args) {
    
//     System.out.println("this is costom class");
//     employee sudhanshu=new employee();
//     employee you=new employee();
//     you.id=15;
//     you.name="akash";
//     you.mom = "xyz";
//     you.dad="mohan shah";
//     sudhanshu.id=12;
//     sudhanshu.name= "avnish";
//     sudhanshu.mom="nirmala";
//     sudhanshu.dad="vijay";
//     // System.out.println(sudhanshu.id);
//     // System.out.println(sudhanshu.name);
//     sudhanshu.printdetails();
//     you.printdetails();

//  }

// }

// class employe{
    // int slary;
    // String name;
    //  int age;
    // public int getslary(){
      // return slary ;
        // 
    // }
    // public String getname(){
        // return name;
    // }
    // public int getage(){
      // return age;
    // }
// }
// public class oops {
// 
    // public static void main(String[] args) {
        //  employe exp= new employe();
        //  exp.slary=345;
        //  exp.name="aarav";
        //  exp.age=19;
      //  System.out.println(exp.getslary());
      //  System.out.println(exp.getname());
      //  System.out.println(exp.getage());
      // 
    // }
// }
// 
  

//   // class cellphome{
//     // 
//   // public void ringing(){
//     // System.out.println("ringing");
//   // }
//   // public  void vibrate(){
//     // System.out.println("vibrate");
//   // }
//   // public void call(){
//     // System.out.println("call");
//   // }
//   // }
// // public class oops {

//   // public static void main(String[] args) {
//         // 
//   // cellphome poco= new cellphome();
//   // poco.ringing();
//   // poco.vibrate();
//   // poco.call();

//   // }
// // 

// // }

 import java.util.Scanner;

 class square{
  Scanner sc= new Scanner(System.in);
 
 
 public int area(){
     int side =sc.nextInt();
     return side*side;
  }

 public class oops {
 
  public static void main(String[] args) {
    square sq= new square();
    sq.area();
    System.out.println(sq.area());
    
  }
 }
}