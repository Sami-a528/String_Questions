import java.util.Scanner;

public class ForInpute {

    public static void main(String[] args) {
        System.out.println("Enter your Name");
        Scanner sc = new Scanner(System.in);
        String name;
        //name = sc.next();
        name = sc.nextLine();//sc.nextLine() for find fullname with space like as sami alam
        System.out.println(name);
        String fullname = "Samiullah alam";
        System.out.println(fullname.length());
        sc.close();
    }
}