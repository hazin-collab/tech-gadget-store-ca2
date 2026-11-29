import java.util.ArrayList;
import java.util.List;

public class EmployeeSearch {
    public static List<Employee> findAll(List<Employee> sorted, String name) {
        List<Employee> matches = new ArrayList<>();
        int index = find(sorted, name, 0, sorted.size() - 1);
        if (index == -1) return matches;

        // Equal names are neighbours in the sorted list.
        while (index > 0 && sorted.get(index - 1).name().equalsIgnoreCase(name)) index--;
        while (index < sorted.size() && sorted.get(index).name().equalsIgnoreCase(name)) {
            matches.add(sorted.get(index++));
        }
        return matches;
    }

    private static int find(List<Employee> sorted, String name, int low, int high) {
        if (low > high) return -1;
        int middle = low + (high - low) / 2;
        int order = name.compareToIgnoreCase(sorted.get(middle).name());
        if (order == 0) return middle;
        if (order < 0) return find(sorted, name, low, middle - 1);
        return find(sorted, name, middle + 1, high);
    }
}
