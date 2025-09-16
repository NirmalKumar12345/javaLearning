import java.util.Scanner;

// compare 2 string
// class str{
//     public static void main(String args[]){
//         //new object address different
//         String c = new String("Apple");
//         String d = new String("Apple");
//         if(c.equals(d))//==> it compare the content
//         {
//             System.out.print("=");
//         }else{
//             System.out.print("!=");
//         }
//         //same object address same
//         String a = "One";
//         String b = "One";
//         if(a==b)//==> it compare the address
//         {
//             System.out.print("Equal");
//         }
//         else
//         {
//             System.out.print("Not Equal");
//         }
//     }
// }

// class mark{
//     public static void main(String args[])
//     {
//         Scanner scan = new Scanner(System.in);
//         int mark = scan.nextInt();
//         if(mark>35)
//         {
//             System.out.print("Pass");
//         }
//         else
//         {
//             System.out.print("Fail");
//         }
//     }
// }


// class check{
//     public static void main(String args[])
//     {
//         Scanner scan = new Scanner(System.in);
//         int number = scan.nextInt();
//         if(number % 3 ==0 && number % 5 ==0){
//             System.out.print(number+" is divisble by 3 and 5");
//         }
//         else
//         {
//             System.out.print(number+" is not divisble by 3 and 5");
//         }
//     }
// }

// nested if and else if

// class checkmark{
//     public static void main(String args[]){
//         Scanner scan = new Scanner(System.in);
//         int mark = scan.nextInt();
//         if(mark<50)
//         {
//             System.out.print("You need to improve");
//         }
//         else if(mark>=50 && mark<=70){
//             System.out.print("Good Job");
//         }
//         else if(mark>=71 && mark<=100){
//             System.out.print("Excellent performance");
//         }
//         else{
//             System.out.print("Invalid Max mark is 100");
//         }
//     }
// }

class salary{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your Salary:");
        int salary = scan.nextInt();
        System.out.println("Enter your Age:");
        int age = scan.nextInt();
        System.out.print("Enter loan amount:");
        int loanamount = scan.nextInt();
        if(salary>=20000 || age<=25){
             System.out.println("You are eligible for loan");
            if(loanamount<=50000){
            System.out.print("You are loan amount accepted");
            }
            else{
                System.out.print("Max loan amount is 50000");
            }
        }
        else{
            System.out.print("You are not eligible for loan");
        }
    }
}