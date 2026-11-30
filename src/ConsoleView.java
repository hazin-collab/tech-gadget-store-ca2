import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner input;
    private final PrintStream output;

    public ConsoleView(InputStream input, PrintStream output) {
        this.input = new Scanner(input);
        this.output = output;
    }

    public void show(String text) { output.println(text); }

    public String prompt(String label) {
        while (true) {
            output.print(label + ": ");
            if (!input.hasNextLine()) return null;
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            show("Please enter a value.");
        }
    }

    public <T> T choose(String label, List<T> options) {
        output.println();
        for (int i = 0; i < options.size(); i++) {
            show((i + 1) + ". " + options.get(i));
            output.println();
        }
        while (true) {
            String value = prompt(label);
            if (value == null) return null;
            try {
                int number = Integer.parseInt(value);
                if (number >= 1 && number <= options.size()) {
                    output.println();
                    return options.get(number - 1);
                }
            } catch (NumberFormatException ignored) {
                // Repeat the prompt for non-numeric input.
            }
            show("Choose a number from 1 to " + options.size() + ".");
        }
    }
}
