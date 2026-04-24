import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

class ChatWaker {
    static int runningTime = -300;

    public static void main() {
        IO.println("Welcome to Chat Waker World.");
        // Schedule a task to run every 5 minutes (300 seconds)
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

        Runnable wakeTask = () -> {
            try {
                // Simulate keyboard activity (e.g., press SHIFT) to wake up chat app
                Robot robot = new Robot();
                robot.keyPress(KeyEvent.VK_SHIFT);
                robot.keyRelease(KeyEvent.VK_SHIFT);
                //                System.out.println("Chat wake-up signal sent: " + new java.util.Date());
                runningTime = runningTime + 300;
                showUpTime();

            } catch (Exception e) {
                IO.println(e.getMessage());
            }
        };


        // Start the task: initial delay 0, repeat every 300 seconds
        executor.scheduleAtFixedRate(wakeTask, 0, 300, TimeUnit.SECONDS);

    }

    public static void showUpTime() {
        int hours = runningTime / 3600;
        int minutes = (runningTime % 3600) / 60;
        int seconds = runningTime % 60;

        String timeString = String.format("running time -----> " + "%02d:%02d:%02d", hours, minutes, seconds);
        IO.println(timeString);
    }
}