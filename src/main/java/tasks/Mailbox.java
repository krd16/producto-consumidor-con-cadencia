package tasks;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Mailbox {
    private AtomicReference<String> sysHour = null;
    private AtomicInteger execSecuence = new AtomicInteger(0);

    public Mailbox() {}

    public String getSysHour() {
        return sysHour.get();
    }

    public void setSysHour(String sysHour) {
        this.sysHour.set(sysHour);
    }

    public int getExecSecuence() {
        return execSecuence.get();
    }

    public void setExecSecuence(int execSecuence) {
        this.execSecuence.set(execSecuence);
    }
}
