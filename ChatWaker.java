import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.awt.Robot;
import java.awt.event.KeyEvent;



public class ChatWaker {
    public static void main(String[] args) {
        // Schedule a task to run every 5 minutes (300 seconds)
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
        
        Runnable wakeTask = () -> {
            try {
                // Simulate keyboard activity (e.g., press SHIFT) to wake up chat app
                Robot robot = new Robot();
                robot.keyPress(KeyEvent.VK_SHIFT);
                robot.keyRelease(KeyEvent.VK_SHIFT);
                System.out.println("Chat wake-up signal sent: " + new java.util.Date());
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        };



        // Start the task: initial delay 0, repeat every 300 seconds
        executor.scheduleAtFixedRate(wakeTask, 0, 300, TimeUnit.SECONDS);
    }
}