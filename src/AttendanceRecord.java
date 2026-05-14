package javacase;

class AttendanceRecord {
    int studentId;
    String sessionSubject;
    boolean present;

    AttendanceRecord(int studentId, String sessionSubject) {
        this.studentId = studentId;
        this.sessionSubject = sessionSubject;
        this.present = false;
    }

    void markPresent() {
        present = true;
        System.out.println("[Attendance] Student " + studentId + " marked PRESENT in: " + sessionSubject);
    }

    void markAbsent() {
        present = false;
        System.out.println("[Attendance] Student " + studentId + " marked ABSENT in: " + sessionSubject);
    }
}