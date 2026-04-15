package alarmclock;

import java.util.ArrayList;

public class AlarmManager {
    ArrayList<Alarm> list = new ArrayList<>();

    void add(String t) {
        list.add(new Alarm(t));
    }

    void remove(int i) {
        if (i >= 0 && i < list.size()) {
            list.remove(i);
        }
    }

    ArrayList<Alarm> get() {
        return list;
    }
}