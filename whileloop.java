import java.util.*;

// class demo{
//     public static void main(String args[]){
//         int i=1;
//         while(i<=5){
//             System.out.println(i);
//             i++;
//         }
//     }
// }

//get input from user that user until enter 10 greater

class doex{
   public static void main(String args[]){
    Scanner scan = new Scanner(System.in);
    int no=0;
    do{
    System.out.print("Enter No greater than 10:");
    no = scan.nextInt();
    }while(no<10);
   }
}