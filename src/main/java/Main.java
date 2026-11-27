import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public class Main {
    static final int THREAD_NUM = 3;

    public static void main(String[] args) {
        final ScheduledThreadPoolExecutor l_Executor = (ScheduledThreadPoolExecutor) Executors.newFixedThreadPool(THREAD_NUM);


    }
}
