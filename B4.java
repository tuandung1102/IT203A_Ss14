import java.util.*;

public class B4 {
    public static void main(String[] args) {
        List<String> cases = Arrays.asList(
                "Cúm A", "Sốt xuất huyết", "Cúm A",
                "Covid-19", "Cúm A", "Sốt xuất huyết"
        );

        Map<String, Integer> stats = new TreeMap<>();

        for (String disease : cases) {
            stats.put(disease, stats.getOrDefault(disease, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}