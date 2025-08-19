import java.util.Scanner;

public class conditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input your Amount: ");
        int notebook = 40;
        int pen = 10;
        int amount = sc.nextInt();
        if (amount > 10 && amount < 50) {
            System.out.println("the user can buy notebook only or only pen");
            System.out.println("get more cash");
        } else if (amount < 10){
            System.out.println("cannot buy anything");
        } else {
            System.out.println("can get both");
        }

     }
 }

