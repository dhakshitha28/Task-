import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<String> userName = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Welcome to the Task Manager");
            System.out.println("Enter your name:");
            String name = scanner.next();
            if (userName.contains(name)) {
                System.out.println("We Welcome you " + name);
            } else {
                userName.add(name);
            }
            System.out.println("what are the operation you can done by me");
            System.out.println("1.Add task");
            System.out.println("2.List ALL task");
            System.out.println("3.Update Task");
            System.out.println("4.Delete Task");
            System.out.println("Which one you want to explored by me?");
            scanner.nextInt();
        }
    }
}