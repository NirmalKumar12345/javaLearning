import java.util.*;

// public class garden{
//     int apple_price = 20;
//     int apple_count = 5;
//     void total_money(){
//         System.out.print("Total Money:"+apple_price*apple_count);
//     }
//     public static void main(String args[]){
//         garden total_amount = new garden();
//         total_amount.total_money();
//     }
// }

// public class garden{
//     void getchoclet(int Money){
//         System.out.println(Money);
//         System.out.print("Choclate Purchased");
//     }
//     public static void main(String args[]){
//         garden obj = new garden();
//         obj.getchoclet(20);
//     }
// }

public class garden{
    void sum(int a,int b){
        System.out.println("Addition:");
        System.out.println(a+b);
    }
     void sub(int a,int b){
        System.out.println("Subtraction:");
        System.out.println(a-b);
    }
     void mul(int a,int b){
        System.out.println("Multiplication:");
        System.out.println(a*b);
    }
     void div(int a,int b){
        System.out.print("Divisions:");
        System.out.println(a/b);
    }
    public static void main(String args[]){
        garden obj = new garden();
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter No1:");
        int a = scan.nextInt();
        System.out.println("Enter No2:");
        int b = scan.nextInt();
        obj.sum(a,b);
        obj.sub(a,b);
        obj.mul(a,b);
        obj.div(a,b);
    }
}