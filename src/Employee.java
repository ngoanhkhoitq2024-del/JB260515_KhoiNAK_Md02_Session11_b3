public abstract class Employee {
    private int id;
    private String name;

    // Constructor
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Gettter, Setter
    public int getId() {
        return id;
    }
    public void setId() {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public abstract double calculateSalary();

    public void showInfo() {
        System.out.println("\nID: " + id + " - " + "Tên: " + name);
    }
}
