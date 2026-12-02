import tasks.HourTask;
import tasks.Mailbox;
import tasks.PrintTask;
import tasks.SecuenceTask;

import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {
    static final int THREAD_NUM = 3;
    static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {
        final ScheduledThreadPoolExecutor l_Executor = (ScheduledThreadPoolExecutor) Executors.newScheduledThreadPool(THREAD_NUM);
        final Mailbox l_Mailbox = new Mailbox();

        l_Executor.scheduleWithFixedDelay(new HourTask(l_Mailbox, FORMATTER), 2, 3, TimeUnit.SECONDS);
        l_Executor.scheduleWithFixedDelay(new SecuenceTask(l_Mailbox), 0, 5, TimeUnit.SECONDS);
        l_Executor.scheduleWithFixedDelay(new PrintTask(l_Mailbox, FORMATTER), 0, 1, TimeUnit.SECONDS);


    }
}
