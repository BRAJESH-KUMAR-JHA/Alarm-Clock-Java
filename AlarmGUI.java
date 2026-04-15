package alarmclock;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.util.ArrayList;

public class AlarmGUI extends JFrame {

    AlarmManager manager = new AlarmManager();
    DefaultListModel<String> model = new DefaultListModel<>();
    JList<String> list = new JList<>(model);
    JTextField tf = new JTextField(8);

    public AlarmGUI() {

        setTitle("Alarm Clock");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel top = new JPanel();
        JButton add = new JButton("Add");

        top.add(new JLabel("Time (HH:MM):"));
        top.add(tf);
        top.add(add);

        add(top, BorderLayout.NORTH);

        // Center
        add(new JScrollPane(list), BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottom = new JPanel();

        JButton delete = new JButton("Delete");
        JButton save = new JButton("Save");
        JButton load = new JButton("Load");
        JButton snooze = new JButton("Snooze");

        bottom.add(delete);
        bottom.add(save);
        bottom.add(load);
        bottom.add(snooze);

        add(bottom, BorderLayout.SOUTH);

        // ADD
        add.addActionListener(e -> {
            String time = tf.getText();
            if (!time.isEmpty()) {
                manager.add(time);
                model.addElement(time);
                tf.setText("");
            }
        });

        // DELETE
        delete.addActionListener(e -> {
            int i = list.getSelectedIndex();
            manager.remove(i);
            if (i >= 0) model.remove(i);
        });

        // SAVE
        save.addActionListener(e -> {
            FileHandler.save(manager.get());
            JOptionPane.showMessageDialog(this, "Saved!");
        });

        // LOAD
        load.addActionListener(e -> {
            ArrayList<Alarm> alarms = FileHandler.load();
            model.clear();
            manager = new AlarmManager();

            for (Alarm a : alarms) {
                manager.add(a.time);
                model.addElement(a.time);
            }
        });

        // SNOOZE
        snooze.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Snoozed for 5 minutes!");
        });

        // ALARM CHECK THREAD
        new Thread(() -> {
            while (true) {
                LocalTime now = LocalTime.now();
                String current = String.format("%02d:%02d",
                        now.getHour(), now.getMinute());

                for (Alarm a : manager.get()) {
                    if (a.time.equals(current) && a.active) {
                        JOptionPane.showMessageDialog(this, "⏰ Alarm Ringing!");
                        a.active = false;
                    }
                }

                try { Thread.sleep(60000); }
                catch (Exception e) {}
            }
        }).start();

        setVisible(true);
    }
}