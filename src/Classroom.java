package javacase;

class Classroom {
    String roomId;
    int capacity;
    boolean available;
    String assignedCourse;

    Classroom(String roomId, int capacity) {
        this.roomId = roomId;
        this.capacity = capacity;
        this.available = true;
        this.assignedCourse = "-";
    }

    void checkAvailability() {
        System.out.println("[Classroom] Room " + roomId + " | Capacity: " + capacity +
                " | " + (available ? "AVAILABLE" : "OCCUPIED") +
                " | Course: " + assignedCourse);
    }

    void assignRoom(String course) {
        if (available) {
            available = false;
            assignedCourse = course;
            System.out.println("[Classroom] Room " + roomId + " assigned to: " + course);
        } else {
            System.out.println("[Classroom] Room " + roomId + " is already occupied by: " + assignedCourse);
        }
    }

    void freeRoom() {
        available = true;
        assignedCourse = "-";
        System.out.println("[Classroom] Room " + roomId + " is now FREE.");
    }
}