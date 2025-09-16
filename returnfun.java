import java.util.*;

// public class returnfun{
//     int sum(int a,int b){
//         int c = a+b;
//         return c;
//     }
//     public static void main(String args[]){
//         returnfun obj = new returnfun();
//         int sum1 = obj.sum(10,20);
//         System.out.print(sum1);
//     }
// }

// public class returnfun{
//     String getname(){
//       return "Nirmal";
//     }
//     String getphone(){
//         return "9025751238";
//     }
//     public static void main(String[] args){
//         returnfun obj = new returnfun();
//         String username = obj.getname();
//         String phone = obj.getphone();
//         System.out.println(username);
//         System.out.print(phone);
//     }
// }


//find evenorodd
// public class returnfun{
//  int evenorodd(int num){
//     if(num%2==0){
//         System.out.println(num+" is Even Number");
//     }
//     else{
//         System.out.println(num+" is Odd Number");
//     }
//     return num;
//  }
//  public static void main(String args[]){
//     Scanner scan = new Scanner(System.in);
//     System.out.println("Enter No:");
//     int num = scan.nextInt();
//     returnfun obj = new returnfun();
//     obj.evenorodd(num);
    
//  }
// }

//find pass or fail

// public class returnfun{
//     String passorfail(int mark){
//         if(mark>=35 && mark<=100){
//             return "Pass";
//         }
//         else if(mark>100)
//         {
//             return "Invalid max mark 100";
//         }
//         else
//         {
//             return "Fail";
//         }
//     }
//     public static void main(String args[]){
//         Scanner scan = new Scanner(System.in);
//         System.out.println("Enter Mark:");
//         int marks = scan.nextInt();
//         returnfun total_mark = new returnfun();
//         String score = total_mark.passorfail(marks);
//         System.out.println(score);
//     }
// }

//method overloading

public class returnfun{
    void sum(int a,int b){
        System.out.println(a+b);
    }
    void sum(int a,int b,int c){
        System.out.println(a+b+c);
    }
    public static void main(String args[]){
        returnfun obj = new returnfun();
        obj.sum(2,3);
        obj.sum(4,5,6);
    }
}
