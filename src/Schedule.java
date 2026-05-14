package javacase;

class Schedule {
    String[] sessions;
    int count;

    Schedule() {
        this.sessions = new String[20];
        this.count = 0;
    }

    void addSession(String session) {
        if (count < 20) {
            sessions[count] = session;
            count++;
        } else {
            System.out.println("[Schedule] Schedule is full.");
        }
    }

    void displaySchedule() {
        System.out.println("+--------------------------------------------------+");
        System.out.println("|                  CLASS SCHEDULE                  |");
        System.out.println("+--------------------------------------------------+");
        if (count == 0) {
            System.out.println("|  No sessions scheduled yet.                      |");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println("| [" + (i + 1) + "] " + sessions[i]);
            }
        }
        System.out.println("+--------------------------------------------------+");
    }
}
