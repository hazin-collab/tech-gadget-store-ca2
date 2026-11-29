public enum MenuOption {
    PREVIEW("Preview first three employees"), EXIT("Exit"), SORT("Sort employees by name"),
    SEARCH("Search by full name"), ADD("Add employee"), TREE("Display employee hierarchy");

    private final String label;
    MenuOption(String label) { this.label = label; }
    @Override
    public String toString() { return label; }
}
