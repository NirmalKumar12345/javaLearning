import java.util.Scanner;
// class arr{
//     public static void main(String args[]){
//         String[] playlist ={"s1","s2","s3"};
//         System.out.print(playlist[2]);
//     }
// }

//get input 5 no using for and array

// class get{
//     public static void main(String args[]){
//         Scanner scan = new Scanner(System.in);
//         int[] marks= new int[5];
//         for(int i=0;i<=4;i++){
//             marks[i]= scan.nextInt();
//         }
//         for(int i=0;i<=4;i++){
//             System.out.println(marks[i]);
//         }
//     }
// }

//find middle element get array size input for user 
class arrmiddle{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int size = scan.nextInt();
        int[] marks = new int[size];
        for(int i=0;i<=size-1;i++){
            marks[i]=scan.nextInt();
        }
        if(size==0){
            System.out.print("Array is empty");
        }
        else if(size%2==1){
            int mid=size/2;
            System.out.print("Middle element is:"+marks[mid]);
        }
        else
        {
            int mid1=size/2-1;
            int mid2=size/2;
            System.out.print("Middle elements are:"+marks[mid1]+"and"+marks[mid2]);
        }
    }
}
