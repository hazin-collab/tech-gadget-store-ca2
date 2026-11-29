import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;

public class DirectoryController {
    private final ConsoleView view;

    public DirectoryController(ConsoleView view) { this.view = view; }

    public void run() {
        view.show("Tech Gadget Department Store | Staff directory");
        EmployeeDirectory directory;
        while (true) {
            String filename = view.prompt("Employee filename");
            if (filename == null) return;
            try {
                directory = new EmployeeDirectory(EmployeeFileReader.read(Path.of(filename)));
                break;
            } catch (IOException | InvalidPathException e) {
                view.show("Could not load file: " + e.getMessage());
            }
        }
        view.show("Loaded " + directory.staff().size() + " employees.");
        while (true) {
            MenuOption option = view.choose("Choice", List.of(MenuOption.values()));
            if (option == null || option == MenuOption.EXIT) return;
            switch (option) {
                case PREVIEW -> {
                    for (int i = 0; i < Math.min(3, directory.staff().size()); i++) {
                        view.show(directory.staff().get(i).toString());
                    }
                }
                case SORT -> {
                    view.show("Showing " + Math.min(20, directory.sorted().size()) + " of "
                            + directory.sorted().size() + " employees in alphabetical order:");
                    for (int i = 0; i < Math.min(20, directory.sorted().size()); i++) {
                        view.show(directory.sorted().get(i).name());
                    }
                }
                case SEARCH -> search(directory);
                case ADD -> add(directory);
                case TREE -> showHierarchy(directory);
            }
        }
    }

    private void search(EmployeeDirectory directory) {
        String name = view.prompt("Enter full name");
        if (name == null) return;
        List<Employee> matches = directory.search(name);
        if (matches.isEmpty()) view.show("No employee found for " + name + ".");
        for (Employee employee : matches) view.show(employee.toString());
    }

    private void add(EmployeeDirectory directory) {
        String name = view.prompt("Employee name");
        if (name == null) return;
        ManagerType role = view.choose("Manager type", List.of(ManagerType.values()));
        if (role == null) return;
        String department = view.choose("Department", directory.departments());
        if (department == null) return;
        directory.add(new Employee(name, role, department));
        view.show("Employees added this session:");
        for (Employee employee : directory.added()) view.show(employee.toString());
    }

    private void showHierarchy(EmployeeDirectory directory) {
        EmployeeTree tree = new EmployeeTree();
        for (Employee employee : directory.staff()) tree.insert(employee);
        List<List<Employee>> levels = tree.levels();
        for (int i = 0; i < levels.size(); i++) {
            view.show("Level " + (i + 1));
            for (Employee employee : levels.get(i)) view.show("  " + employee);
        }
        view.show("Height (levels): " + levels.size() + " | Total nodes: " + tree.count());
    }
}
