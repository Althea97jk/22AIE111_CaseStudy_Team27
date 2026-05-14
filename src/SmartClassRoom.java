package javacase;

import java.util.Scanner;
public class SmartClassRoom {
    static Student[] students = new Student[10];
    static Faculty[] facultyArr = new Faculty[5];
    static Classroom[] classrooms = new Classroom[5];
    static Session[] sessions = new Session[10];
    static Resources[] resources = new Resources[10];
    static AttendanceRecord[] attendanceRecords = new AttendanceRecord[50];
    static int studentCount = 0;
    static int facultyCount = 0;
    static int classroomCount = 0;
    static int sessionCount = 0;
    static int resourceCount = 0;
    static int attendanceCount = 0;
    static Schedule masterSchedule;
    static Admin admin = new Admin();
    static SystemMoniter sysMonitor;
    static void seedData() {
        students[0] = new Student(1, "Kusuma",  "CSE-AI");
        students[1] = new Student(2, "Sahitha", "CSE-AI");
        students[2] = new Student(3, "Arjun",   "CSE-AI");
        students[3] = new Student(4, "Priya",   "ECE");
        students[4] = new Student(5, "Rahul",   "ECE");
        students[5] = new Student(6, "Anjali",  "MECH" , 101);
        studentCount = 6;
        facultyArr[0] = new Faculty(101, "Dr. Anitha",  "OOP in Java", 101);
        facultyArr[1] = new Faculty(102, "Prof. Kumar", "Data Structures", 102);
        facultyArr[2] = new Faculty(103, "Dr. Meena",   "DBMS", 103);
        facultyArr[3] = new Faculty(104, "Dr. Ravi",    "Algorithms");
        facultyCount = 4;
        admin.setAdminId(1);
        admin.setName("AdminUser");
        classrooms[0] = new Classroom("A101", 60);
        classrooms[1] = new Classroom("B202", 40);
        classrooms[2] = new Classroom("C303", 80);
        classrooms[3] = new Classroom("D404", 30);
        classroomCount = 4;
        sessions[0] = new Session(301, "OOP in Java",     "2025-05-12", "9:00 AM");
        sessions[1] = new Session(302, "Data Structures", "2025-05-12", "11:00 AM");
        sessions[2] = new Session(303, "DBMS",            "2025-05-13", "9:00 AM");
        sessions[3] = new Session(304, "OOP in Java",     "2025-05-14", "9:00 AM");
        sessions[4] = new Session(305, "Data Structures", "2025-05-14", "2:00 PM");
        sessionCount = 5;
        masterSchedule = new Schedule();
        masterSchedule.addSession("OOP in Java       | Mon & Wed  9:00 AM  | Room A101 | Dr. Anitha");
        masterSchedule.addSession("Data Structures   | Mon & Wed 11:00 AM  | Room B202 | Prof. Kumar");
        masterSchedule.addSession("DBMS              | Tue & Thu  9:00 AM  | Room C303 | Dr. Meena");
        masterSchedule.addSession("OOP Lab           | Friday     2:00 PM  | Room D404 | Dr. Anitha");
        masterSchedule.addSession("DS Lab            | Friday     4:00 PM  | Room A101 | Prof. Kumar");
        resources[0] = new Resources("R01", "Java_Chapter3_Slides.pdf",  "Dr. Anitha");
        resources[1] = new Resources("R02", "DS_LinkedList_Notes.pdf",   "Prof. Kumar");
        resources[2] = new Resources("R03", "DBMS_ER_Diagrams.pptx",    "Dr. Meena");
        resources[3] = new Resources("R04", "OOP_Assignment1.pdf",       "Dr. Anitha");
        resources[4] = new Resources("R05", "DS_Practice_Problems.pdf",  "Prof. Kumar");
        resourceCount = 5;
        for (int i = 0; i < studentCount; i++) {
    for (int j = 0; j < sessionCount; j++) {

        AttendanceRecord rec =
            new AttendanceRecord(
                students[i].id,
                sessions[j].subject
            );

        attendanceRecords[attendanceCount] = rec;
        attendanceCount++;
    }
}
        classrooms[0].assignRoom("OOP in Java");
        classrooms[2].assignRoom("DBMS");
        sysMonitor = new SystemMoniter("SmartCampus");
        for (int i = 0; i < attendanceCount; i++) {
            sysMonitor.addRecord(attendanceRecords[i]);
        }
    }
    static Student findStudent(String name) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].name.equalsIgnoreCase(name)) return students[i];
        }
        return null;
    }
    static Faculty findFaculty(String name) {
        for (int i = 0; i < facultyCount; i++) {
            if (facultyArr[i].name.equalsIgnoreCase(name)) return facultyArr[i];
        }
        return null;
    }
    static void listStudents() {
        System.out.println("\n-- Students --");
        for (int i = 0; i < studentCount; i++) {
            System.out.println("  [" + (i+1) + "] ID: " + students[i].id +
                    " | " + students[i].name + " | " + students[i].course);
        }
    }
    static void listFaculty() {
        System.out.println("\n-- Faculty --");
        for (int i = 0; i < facultyCount; i++) {
            System.out.println("  [" + (i+1) + "] ID: " + facultyArr[i].id +
                    " | " + facultyArr[i].name + " | " + facultyArr[i].subject);
        }
    }
    static void listSessions() {
        System.out.println("\n-- Sessions --");
        for (int i = 0; i < sessionCount; i++) {
            System.out.println("  [" + (i+1) + "] " + sessions[i].subject +
                    " | " + sessions[i].date + " " + sessions[i].time);
        }
    }
    static void listClassrooms() {
        System.out.println("\n-- Classrooms --");
        for (int i = 0; i < classroomCount; i++) {
            classrooms[i].checkAvailability();
        }
    }
    static void listResources() {
        System.out.println("\n-- Resources --");
        for (int i = 0; i < resourceCount; i++) {
            System.out.println("  [" + (i+1) + "] " + resources[i].title +
                    " | By: " + resources[i].uploadedBy);
        }
    }
    static void studentPortal(Scanner sc) {
        listStudents();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        Student me = findStudent(name);
        if (me == null) { System.out.println("Student not found."); return; }
        System.out.println("Welcome, " + me.name + "!");
        boolean running = true;
        while (running) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("  1. View Schedule");
            System.out.println("  2. Check My Attendance");
            System.out.println("  3. View Resources");
            System.out.println("  4. Download a Resource");
            System.out.println("  0. Logout");
            System.out.print("Choice: ");
            int ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1:
                    me.viewSchedule(masterSchedule);
                    break;
                case 2:
                    me.checkAttendance();
                    break;
                case 3:
                    listResources();
                    break;
                case 4:
                    listResources();
                    System.out.print("Enter resource number: ");
                    int rn = Integer.parseInt(sc.nextLine()) - 1;
                    if (rn >= 0 && rn < resourceCount) me.accessResources(resources[rn]);
                    else System.out.println("Invalid number.");
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye, " + me.name + "!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    static void facultyPortal(Scanner sc) {
        listFaculty();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        Faculty me = findFaculty(name);
        if (me == null) { System.out.println("Faculty not found."); return; }
        System.out.println("Welcome, " + me.name + "!");
        boolean running = true;
        while (running) {
            System.out.println("\n--- Faculty Menu ---");
            System.out.println("  1. View Schedule");
            System.out.println("  2. Conduct a Session");
            System.out.println("  3. Mark Attendance");
            System.out.println("  4. Upload Resource");
            System.out.println("  5. View Resources");
            System.out.println("  6. End a Session");
            System.out.println("  0. Logout");
            System.out.print("Choice: ");
            int ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1:
                    masterSchedule.displaySchedule();
                    break;
                case 2:
                    listSessions();
                    System.out.print("Enter session number: ");
                    int si = Integer.parseInt(sc.nextLine()) - 1;
                    if (si >= 0 && si < sessionCount) me.conductClass(sessions[si]);
                    else System.out.println("Invalid number.");
                    break;
                case 3:
                    listStudents();
                    listSessions();
                    System.out.print("Enter student number: ");
                    int sti = Integer.parseInt(sc.nextLine()) - 1;
                    System.out.print("Enter session number: ");
                    int sei = Integer.parseInt(sc.nextLine()) - 1;
                    if (sti >= 0 && sti < studentCount && sei >= 0 && sei < sessionCount) {
                        AttendanceRecord rec = new AttendanceRecord(students[sti].id, sessions[sei].subject);
                        System.out.print("Mark present? (yes/no): ");
                        boolean present = sc.nextLine().equalsIgnoreCase("yes");
                        me.markAttendance(rec, present);
                        if (present) students[sti].incrementAttendance();
                        attendanceRecords[attendanceCount] = rec;
                        attendanceCount++;
                        sysMonitor.addRecord(rec);
                    } else System.out.println("Invalid input.");
                    break;
                case 4:
                    System.out.print("Enter resource title: ");
                    String title = sc.nextLine();
                    resources[resourceCount] = new Resources("R0" + (resourceCount + 1), title, me.name);
                    resourceCount++;
                    System.out.println("[Faculty] Resource uploaded: " + title);
                    break;
                case 5:
                    listResources();
                    break;
                case 6:
                    listSessions();
                    System.out.print("Enter session number to end: ");
                    int ei = Integer.parseInt(sc.nextLine()) - 1;
                    if (ei >= 0 && ei < sessionCount) sessions[ei].endSession();
                    else System.out.println("Invalid number.");
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye, " + me.name + "!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    static void adminPortal(Scanner sc) {
        System.out.print("Enter admin name: ");
        String name = sc.nextLine();
        if (!name.equalsIgnoreCase(admin.getName())) { System.out.println("Admin not found."); return; }
        System.out.println("Welcome, " + admin.getName() + "!");
        boolean running = true;
        while (running) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("  1. View Schedule");
            System.out.println("  2. Add Session to Schedule");
            System.out.println("  3. View All Classrooms");
            System.out.println("  4. Allocate Classroom");
            System.out.println("  5. Free a Classroom");
            System.out.println("  6. View All Students");
            System.out.println("  7. View All Faculty");
            System.out.println("  8. Add New Student");
            System.out.println("  9. Add New Faculty");
            System.out.println(" 10. View All Sessions");
            System.out.println(" 11. Cancel a Session");
            System.out.println(" 12. View All Resources");
            System.out.println(" 13. Generate Attendance Report");
            System.out.println(" 14. Student Attendance Summary");
            System.out.println(" 15. Monitor System");
            System.out.println("  0. Logout");
            System.out.print("Choice: ");
            int ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1:
                    masterSchedule.displaySchedule();
                    break;
                case 2:
                    System.out.print("Enter session details: ");
                    admin.manageSchedule(masterSchedule, sc.nextLine());
                    break;
                case 3:
                    listClassrooms();
                    break;
                case 4:
                    listClassrooms();
                    System.out.print("Enter classroom number: ");
                    int ci = Integer.parseInt(sc.nextLine()) - 1;
                    if (ci >= 0 && ci < classroomCount) {
                        System.out.print("Enter course name: ");
                        admin.allocateClassroom(classrooms[ci], sc.nextLine());
                    } else System.out.println("Invalid number.");
                    break;
                case 5:
                    listClassrooms();
                    System.out.print("Enter classroom number to free: ");
                    int fi = Integer.parseInt(sc.nextLine()) - 1;
                    if (fi >= 0 && fi < classroomCount) classrooms[fi].freeRoom();
                    else System.out.println("Invalid number.");
                    break;
                case 6:
                    listStudents();
                    break;
                case 7:
                    listFaculty();
                    break;
                case 8:
                    System.out.print("Enter student name: ");
                    String sn = sc.nextLine();
                    System.out.print("Enter course: ");
                    String sc2 = sc.nextLine();
                    students[studentCount] = new Student(studentCount + 1, sn, sc2);
                    studentCount++;
                    System.out.println("[Admin] Student added: " + sn);
                    break;
                case 9:
                    System.out.print("Enter faculty name: ");
                    String fn = sc.nextLine();
                    System.out.print("Enter subject: ");
                    String fs = sc.nextLine();
                    facultyArr[facultyCount] = new Faculty(100 + facultyCount + 1, fn, fs);
                    facultyCount++;
                    System.out.println("[Admin] Faculty added: " + fn);
                    break;
                case 10:
                    listSessions();
                    break;
                case 11:
                    listSessions();
                    System.out.print("Enter session number to cancel: ");
                    int csi = Integer.parseInt(sc.nextLine()) - 1;
                    if (csi >= 0 && csi < sessionCount) sessions[csi].cancelSession();
                    else System.out.println("Invalid number.");
                    break;
                case 12:
                    listResources();
                    break;
                case 13:
                    sysMonitor.generateReports();
                    break;
                case 14:
                    System.out.println("\n-- Student Attendance Summary --");
                    for (int i = 0; i < studentCount; i++) {
                        students[i].checkAttendance();
                    }
                    break;
                case 15:
                    sysMonitor.monitorSystem();
                    break;
                case 0:
                    running = false;
                    System.out.println("Logged out. Goodbye, Admin!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    public static void main(String[] args) {
        seedData();
        Scanner scanner = new Scanner(System.in);
        System.out.println("+==========================================+");
        System.out.println("|   Smart Classroom Management System      |");
        System.out.println("+==========================================+");
        System.out.println("  Students: " + studentCount + " | Faculty: " + facultyCount +
                " | Sessions: " + sessionCount + " | Rooms: " + classroomCount);
        boolean mainRunning = true;
        while (mainRunning) {
            System.out.println("\n--- LOGIN PORTAL ---");
            System.out.println("  1. Student Login");
            System.out.println("  2. Faculty Login");
            System.out.println("  3. Admin Login");
            System.out.println("  0. Exit");
            System.out.print("Select role: ");
            int role = Integer.parseInt(scanner.nextLine());
            switch (role) {
                case 1: studentPortal(scanner); break;
                case 2: facultyPortal(scanner); break;
                case 3: adminPortal(scanner); break;
                case 0:
                    mainRunning = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid. Enter 0-3.");
            }
        }
        scanner.close();
    }
}