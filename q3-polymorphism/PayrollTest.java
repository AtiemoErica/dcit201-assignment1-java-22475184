// Name: Erica | Student ID: 22475184 | Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "STF-001", 4500.0),
                new HourlyEmployee("Kofi Boateng", "STF-002", 25.0, 175.0),
                new CommissionEmployee("Efua Osei", "STF-003", 2000.0, 15000.0, 0.08),
                new Intern("Yaw Owusu", "INT-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}