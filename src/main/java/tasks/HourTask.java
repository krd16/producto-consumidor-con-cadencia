package tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HourTask implements Runnable {
    private Mailbox a_Mailbox = null;
    private DateTimeFormatter a_Formatter = null;

    public HourTask(Mailbox p_Mailbox, DateTimeFormatter p_Formatter) {
        a_Mailbox = p_Mailbox;
        a_Formatter = p_Formatter;
    }

    public void run() {
        a_Mailbox.setSysHour(LocalDate.now().format(a_Formatter));
        System.out.println("a");
    }
}
