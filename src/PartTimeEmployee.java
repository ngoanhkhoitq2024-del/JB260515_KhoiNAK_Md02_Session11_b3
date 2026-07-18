public class PartTimeEmployee extends Employee {
    private int workingHours;
    private double hourlyRate;

    // Constructor
    public PartTimeEmployee(int id, String name, int workingHours, double hourlyRate) {
        super(id, name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Số giờ làm việc: " + workingHours + ", Lương theo gờ: " + hourlyRate);
    }
}
