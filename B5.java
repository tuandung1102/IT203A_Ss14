import java.util.*;

class Patient {
    String name;
    int severity;
    int arrivalTime; 

    public Patient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        return name + " (Mức " + severity + ", đến lúc " + formatTime(arrivalTime) + ")";
    }

    private String formatTime(int minutes) {
        int h = minutes / 60;
        int m = minutes % 60;
        return String.format("%02d:%02d", h, m);
    }
}

public class B5 {
    public static void main(String[] args) {
        Set<Patient> queue = new TreeSet<>((p1, p2) -> {
            if (p1.severity != p2.severity)
                return Integer.compare(p1.severity, p2.severity);
            return Integer.compare(p1.arrivalTime, p2.arrivalTime);
        });

        queue.add(new Patient("Bệnh nhân A", 3, 8 * 60));
        queue.add(new Patient("Bệnh nhân B", 1, 8 * 60 + 15));
        queue.add(new Patient("Bệnh nhân C", 1, 8 * 60 + 5));

        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}