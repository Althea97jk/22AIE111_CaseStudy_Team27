package javacase;

public class Admin{
   private int adminId;
   private String name;
   public Admin() {
    }

  
    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }
    public int getAdminId() {
        return adminId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void manageSchedule(Schedule schedule, String newSession) {
        System.out.println("[Admin] " + name + " is updating the schedule.");
        schedule.addSession(newSession);
    }

    public void allocateClassroom(Classroom classroom, String course) {
        System.out.println("[Admin] " + name + " allocating classroom for: " + course);
        classroom.assignRoom(course);
    }
}