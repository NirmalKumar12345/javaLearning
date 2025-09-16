import java.util.*;

public class Functions{
    void iphone(){
        System.out.println("Iphone");
        realme();
        oppo();
    }
    void realme(){
        System.out.println("Realme");
    }

    void oppo(){
        System.out.print("oppo");
    }

    public static void main(String args[]){
        Functions obj = new Functions();
        obj.iphone();
    }
}