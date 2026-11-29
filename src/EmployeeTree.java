import java.util.*;

public class EmployeeTree {
    private static class Node {
        final Employee employee;
        Node left;
        Node right;
        Node(Employee employee) { this.employee = employee; }
    }

    private Node root;
    private int count;
    private final Queue<Node> parentsWithSpace = new ArrayDeque<>();

    public void insert(Employee employee) {
        Node child = new Node(employee);
        if (root == null) {
            root = child;
        } else {
            Node parent = parentsWithSpace.element();
            if (parent.left == null) {
                parent.left = child;
            } else {
                parent.right = child;
                parentsWithSpace.remove();
            }
        }
        parentsWithSpace.add(child);
        count++;
    }

    public int count() { return count; }

    public List<List<Employee>> levels() {
        List<List<Employee>> levels = new ArrayList<>();
        Queue<Node> queue = new ArrayDeque<>();
        if (root != null) queue.add(root);
        while (!queue.isEmpty()) {
            int width = queue.size();
            List<Employee> level = new ArrayList<>();
            for (int i = 0; i < width; i++) {
                Node node = queue.remove();
                level.add(node.employee);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            levels.add(level);
        }
        return levels;
    }
}
