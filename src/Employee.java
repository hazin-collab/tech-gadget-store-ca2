public record Employee(String name, ManagerType managerType, String department) {
    @Override
    public String toString() {
        return name + " | " + managerType + " | " + department;
    }
}
