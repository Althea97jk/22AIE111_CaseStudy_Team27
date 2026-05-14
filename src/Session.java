package javacase;

class Session {
    int sessionId;
    String subject;
    String date;
    String time;

    Session(int sessionId, String subject, String date, String time) {
        this.sessionId = sessionId;
        this.subject = subject;
        this.date = date;
        this.time = time;
    }

    void createSession() {
        System.out.println("[Session] Created - Subject: " + subject + " | Date: " + date + " | Time: " + time);
    }

    void endSession() {
        System.out.println("[Session] Session for " + subject + " has ended.");
    }

    void cancelSession() {
        System.out.println("[Session] Session for " + subject + " has been cancelled.");
    }
}