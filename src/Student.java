package javacase;

class Student extends user {
    String course;
    int attendanceCount;
    int BatchId;

    Student(int studentId, String name, String course) {

        super(studentId, name);

        this.course = course;
        this.attendanceCount = 0;
    }

    Student(int studentId, String name,
            String course, int batchId) {

        super(studentId, name);

        this.course = course;
        this.attendanceCount = 0;
        this.BatchId = batchId;
    }

    @Override
    public void displayInfo() {

        System.out.println("\n--- Student Details ---");

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Student");
    }

    
    public void viewSchedule(Schedule schedule) {
        System.out.println("\n[Student] " + name + " is viewing the schedule:");
        schedule.displaySchedule();
    }

    public void checkAttendance() {
        System.out.println("[Student] " + name + " - Attendance Count: " + attendanceCount);
    }

    public void accessResources(Resources resource) {
        System.out.println("[Student] " + name + " is accessing resource:");
        resource.download();
    }

    public void incrementAttendance() {
        attendanceCount++;
    }
}