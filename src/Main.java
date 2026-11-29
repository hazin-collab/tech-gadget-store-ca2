public class Main {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView(System.in, System.out);
        DirectoryController controller = new DirectoryController(view);
        controller.run();
    }
}
