import java.util.Scanner;

class user{
    public static void main(String args[])
    {
        Scanner user = new Scanner(System.in);
        String username = user.nextLine();
        int userage = user.nextInt();
        user.nextLine();
        String address = user.nextLine();
        System.out.println("My name is "+username);
        System.out.println("My age is "+userage);
        System.out.print("My address is "+address);
    }
}