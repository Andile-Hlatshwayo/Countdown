import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {

        //Java Countdown
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter a # of seconds to countdown from: ");
        int response= scanner.nextInt();
        Timer time=new Timer();
        TimerTask task=new TimerTask() {
            //int count=5;
            int count=response;
            @Override
            public void run() {
                System.out.println(count);
                count--;
                if(count<0) {
                    System.out.println("TIMER 0!!! WAKE UP");
                    time.cancel();//if you don't cancel here it's gon keep on running forever and keep on displaying the sout
                }
            }
        };
        //time.schedule(task,0);
        time.scheduleAtFixedRate(task,0,1000);
    }
}