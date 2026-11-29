import java.util.ArrayList;
import java.util.List;

public class EmployeeSort {
    public static List<Employee> byName(List<Employee> staff) {
        if (staff.size() <= 1) return new ArrayList<>(staff);

        int middle = staff.size() / 2;
        List<Employee> left = byName(staff.subList(0, middle));
        List<Employee> right = byName(staff.subList(middle, staff.size()));
        return merge(left, right);
    }

    private static List<Employee> merge(List<Employee> left, List<Employee> right) {
        List<Employee> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).name().compareToIgnoreCase(right.get(j).name()) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }
}
