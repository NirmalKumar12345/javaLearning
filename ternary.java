import java.util.Scanner;

class ternary{
    public static void main(String args[]){
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter no1:");
        int a = scan.nextInt();
        System.out.println("Enter no2:");
        int b = scan.nextInt();
        int greater = (a>b)?a:b;
        System.out.print(greater+" is greater");
    }
}