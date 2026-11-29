public enum ManagerType {
    HEAD_MANAGER("Head Manager"), SENIOR_MANAGER("Senior Manager"), MANAGER("Manager"),
    ASSISTANT_MANAGER("Assistant Manager"), TEAM_LEAD("Team Lead"), STAFF("Staff");

    private final String label;

    ManagerType(String label) {
        this.label = label;
    }

    public static ManagerType fromJobTitle(String title) {
        for (ManagerType type : values()) {
            if (type.label.equalsIgnoreCase(title.trim())) return type;
        }
        return STAFF;
    }

    @Override
    public String toString() {
        return label;
    }
}
