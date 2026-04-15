package alarmclock;

import java.io.Serializable;

public class Alarm implements Serializable {
    String time;
    boolean active = true;

    public Alarm(String t) {
        time = t;
    }

    public String toString() {
        return time + (active ? " (ON)" : " (OFF)");
    }
}