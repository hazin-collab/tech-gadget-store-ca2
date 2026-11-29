import java.util.*;

public class EmployeeDirectory {
    private final List<Employee> staff;
    private List<Employee> sorted;
    private final List<Employee> added = new ArrayList<>();
    private final List<String> departments;

    public EmployeeDirectory(List<Employee> initial) {
        staff = new ArrayList<>(initial);
        sorted = EmployeeSort.byName(initial);
        departments = new ArrayList<>();
        for (Employee employee : initial) {
            if (!departments.contains(employee.department())) departments.add(employee.department());
        }
        Collections.sort(departments);
    }

    public List<String> departments() { return departments; }
    public List<Employee> staff() { return Collections.unmodifiableList(staff); }
    public List<Employee> sorted() { return Collections.unmodifiableList(sorted); }
    public List<Employee> added() { return Collections.unmodifiableList(added); }

    public List<Employee> search(String name) {
        return EmployeeSearch.findAll(sorted, name);
    }

    public void add(Employee employee) {
        if (employee.name().isBlank() || employee.managerType() == null
                || !departments.contains(employee.department())) {
            throw new IllegalArgumentException("Select a valid name, manager type and department.");
        }
        staff.add(employee);
        sorted = EmployeeSort.byName(staff);
        added.add(employee);
    }
}
