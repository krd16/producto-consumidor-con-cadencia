package tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PrintTask implements Runnable {
    private Mailbox a_Mailbox = null;
    private DateTimeFormatter a_Formatter = null;

    public PrintTask(Mailbox p_Mailbox, DateTimeFormatter p_Formatter) {
        a_Mailbox = p_Mailbox;
        a_Formatter = p_Formatter;
    }

    public void run() {
        System.out.println(
                "IMPRESOR: " + LocalDate.now().format(a_Formatter) +
                        "\nHORA: " + a_Mailbox.getSysHour() +
                        "\nSECUENCIA: " + a_Mailbox.getExecSecuence()
        );
    }
}
