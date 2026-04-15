package alarmclock;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    static void save(ArrayList<Alarm> list) {
        try {
            ObjectOutputStream o =
            new ObjectOutputStream(new FileOutputStream("alarms.dat"));
            o.writeObject(list);
            o.close();
        } catch (Exception e) {
            System.out.println("Save Error");
        }
    }

    static ArrayList<Alarm> load() {
        try {
            ObjectInputStream i =
            new ObjectInputStream(new FileInputStream("alarms.dat"));
            return (ArrayList<Alarm>) i.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}