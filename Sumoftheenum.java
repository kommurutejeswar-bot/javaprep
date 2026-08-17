import java.util.Scanner;
public class Sumoftheenum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter num1: ");
        int num1=sc.nextInt();
        System.out.println("enter num2: ");
        int num2=sc.nextInt();
        System.out.println("enter num3");
        int num3=sc.nextInt();
         int sum=num1+num2+num3;
         System.out.println("sum is:  "+sum);
    }
}
