import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        String name = "Ruby";
        System.out.println(name.length());

        //OPERATORS-divide
        double x = 2;
        double y = 4;
        double div = x / y;
        System.out.println(div);

        //leap year
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year: ");
        int year = sc.nextInt();
        if (year % 4 == 0)
            System.out.println("The year is leap year");
        else
            System.out.println("The year is not leap year");

    }
}


