package javacase;

public class Faculty extends user{
     String subject;
    int BatchId;

    Faculty(int facultyId, String name,
            String subject) {

        super(facultyId, name);

        this.subject = subject;
    }

    Faculty(int facultyId, String name,
            String subject, int batchId) {

        super(facultyId, name);

        this.subject = subject;
        this.BatchId = batchId;
    }

    @Override
    public void displayInfo() {

        System.out.println("\n--- Faculty Details ---");

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Subject: " + subject);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Faculty");
    }

    public void conductClass(Session session) {
        System.out.println("[Faculty] " + name + " is conducting: " + session.subject);
        session.createSession();
    }

    public void markAttendance(AttendanceRecord record, boolean present) {
        if (present) {
            record.markPresent();
        } else {
            record.markAbsent();
        }
    }

    public void uploadResources(Resources resource) {
        System.out.println("[Faculty] " + name + " uploaded resource: " + resource.title);
    }
}