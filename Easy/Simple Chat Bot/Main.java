import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        greetUser();
        getUserName();
        guessUserAge();
        count();
        playQuiz();
    }
    private static void greetUser() {
        // Setting name and birth year of bot.
        String name = "SKYNET";
        int dateOfBirth = LocalDate.now().getYear();

        // Introducing bot to user.
        System.out.printf("Hello! My name is %s.\n", name);
        System.out.printf("I was created in %d.\n", dateOfBirth);
    }
    private static void getUserName() {
        // Getting name of user.
        System.out.println("Please, remind me your name.");
        String userName = scanner.next();
        System.out.printf("What a great name you have, %s!\n", userName);
    }
    private static void guessUserAge() {
        // Guessing user age.
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");
        int remainder3 = scanner.nextInt(), remainder5 = scanner.nextInt(), remainder7 = scanner.nextInt();
        int userAge = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;
        System.out.printf("Your age is %d; that's a good time to start programming!\n", userAge);
    }
    private static void count() {
        // Counting to user number.
        System.out.println("Now I will prove to you that I can count to any number you want.");
        long counterSize = scanner.nextLong();
        for (int i = 0; i <= counterSize; i++) {
            System.out.println(i + "!");
        }
    }
    private static void playQuiz() {
        System.out.println("Which of these is not a Java keyword?");
        int correctAnswer = 3;
        System.out.println("""
                1.static
                2.implements
                3.Scanner
                4.catch""");
        int result;
        while (true) {
            result = scanner.nextInt();
            if (result == correctAnswer)
                break;
            else
                System.out.println("Please, try again.");
        }
        System.out.println("Congratulations, have a nice day!");
    }
}