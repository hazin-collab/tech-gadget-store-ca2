import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EmployeeFileReader {
    private static final String HEADER =
            "First name,Last name,Gender,Email,Salary,Department,Position,Job title,Company";

    public static List<Employee> read(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        if (lines.isEmpty() || !HEADER.equals(lines.get(0).replace("\uFEFF", "").trim())) {
            throw new IOException("Expected the nine-column Applicants_Form header.");
        }
        List<Employee> employees = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).isBlank()) continue;
            String[] fields = lines.get(i).split(",", -1);
            if (fields.length != 9 || fields[0].isBlank() || fields[1].isBlank()
                    || fields[5].isBlank() || fields[7].isBlank()) {
                throw new IOException("Invalid employee on line " + (i + 1));
            }
            employees.add(new Employee(fields[0].trim() + " " + fields[1].trim(),
                    ManagerType.fromJobTitle(fields[7]), fields[5].trim()));
        }
        if (employees.isEmpty()) throw new IOException("No employee records found.");
        return employees;
    }
}
