 import java.util.Scanner;
public class percentagecal {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int obtain_marks=0;
        for (int i = 1; i <= 5; i++) {
            System.out.println("enter the marks of subjects: ");
            int marks=sc.nextInt();
            obtain_marks += marks;
        }
            int total_marks = 500;
            double s_percentage = (obtain_marks * 100.0) / total_marks;
            System.out.println("percentage is: " + s_percentage);

    }
}
