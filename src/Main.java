public class Main {
    public static void main(String[] args) {
        Employee[] employees = { new FullTimeEmployee(1, "Thu Thị C", 15000),
                                 new PartTimeEmployee(2, "The Ha E", 38, 500) };
        for (Employee e : employees) {
            e.showInfo();
            System.out.printf("Lương: %.2f\n", e.calculateSalary());
            if (e instanceof BonusEligible) {
                double bonus = ((BonusEligible) e).calculateBonus();
                System.out.printf("Lương thưởng: %.2f\n", bonus);
            } else {
                System.out.println("Không có thưởng");
            }
        }
    }
}