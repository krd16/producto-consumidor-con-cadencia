package tasks;

public class SecuenceTask implements Runnable {
    private Mailbox a_Mailbox = null;
    private static int a_ExecNum = 0;

    public SecuenceTask(Mailbox p_Mailbox) {
        a_Mailbox = p_Mailbox;
        a_ExecNum++;
    }

    public void run() {
        a_Mailbox.setExecSecuence(a_ExecNum);
    }
}
