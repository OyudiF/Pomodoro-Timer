import java.util.Scanner;

public class Pomodoro {

    private static final int FOCUS_TIME = 25;
    private static final int SHORT_BREAK = 5;
    private static final int LONG_BREAK = 15;

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Pomodoro Timer!!");

        while(true) {
            System.out.println("Choose an Option:");
            System.out.println("1 - Focus (25 minutes)");
            System.out.println("2 - Short Break (5 minutes)");
            System.out.println("3 - Long Break (15 minutes)");
            System.out.println("0 - Close Application");

            System.out.print("Your Option: ");
            int opt = scanner.nextInt();

            switch (opt) {
                case 1:
                    startTimer(FOCUS_TIME, "It's time to focus!");
                    break;
                case 2:
                    startTimer(SHORT_BREAK, "Short break");
                    break;
                case 3:
                    startTimer(LONG_BREAK, "Long break");
                    break;
                case 0:
                    System.out.println("See you later!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Choose a valid option");
            }
        }
    }

    private static void startTimer(int minutes, String message) throws InterruptedException {
        System.out.println("\n" + message);
        int seconds = minutes * 60;

        while (seconds > 0) {
            int min = seconds / 60;
            int sec = seconds % 60;
            System.out.printf("\n%02d:%02d", min, sec);
            Thread.sleep(1000);
            seconds--;
        }

        System.out.println("\nTime's up!");
        SoundPlayer.playSound("C:/Users/felip/Documents/Programming/Java/PomodoroTimer/src/Alarm.wav");
    }
}
