import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class string {
    public static void main(String[] args) {
        String name = "Hi this is Ruby and I am";
        long age = 22;
        String vibe = "And this is my first java code and I am thrilled that i get to code.";
        System.out.println(name);
        System.out.println(age);
        System.out.println(vibe);

        //adding two numbers
        int a = 12;
        int b = 13;
        int total = a + b;
        System.out.println(total);

        //print even number
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int q = sc.nextInt();
        if (q % 2 == 0) {
            System.out.println("The number is EVEN");
        } else {
            System.out.println("The number is ODD");
        }
    }
}

//check leap year
