import java.util.Scanner;
public class calculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first subject marks:");
        int firstsubject=sc.nextInt();
        System.out.println("enter second subject marks:");
        int secondsubject=sc.nextInt();
        System.out.println("enter the third subject marks:");
        int thirdsubject=sc.nextInt();
        int Result=firstsubject+secondsubject+thirdsubject;
        System.out.println("Total:"+Result);
        int  average=Result/3;
        System.out.println("Average marks:"+average);
    }
}