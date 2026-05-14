package javacase;

import java.util.ArrayList;
import java.util.List;

class SystemMoniter {
    String systemName;
    boolean isOnline;
    AttendanceRecord[] records;
    int count;

    SystemMoniter(String systemName) {
        this.systemName = systemName;
        this.isOnline = true;
        this.records = new AttendanceRecord[50];
        this.count = 0;
    }

    void addRecord(AttendanceRecord r) {
        if (count < 50) {
            records[count] = r;
            count++;
        }
    }

    void trackAttendance() {
        int present = 0;
        for (int i = 0; i < count; i++) {
            if (records[i].present) present++;
        }
        System.out.println("[System] Present: " + present + " / " + count);
    }

    void generateReports() {
        System.out.println("\n[System] -- Attendance Report --");
        for (int i = 0; i < count; i++) {
            System.out.println("[System] Student " + records[i].studentId +
                    " -> " + (records[i].present ? "PRESENT" : "ABSENT"));
        }
        trackAttendance();
        System.out.println("[System] --------------------------------");
    }

    void monitorSystem() {
        System.out.println("[System] " + systemName + " is " + (isOnline ? "ONLINE" : "OFFLINE"));
    }
}