import java.util.ArrayList;
public class Payroll {
    public static void main(String[] args) {
        int totalSalary;
        ArrayList <String> employees = new ArrayList<>();
            employees.add("John");
            employees.add("Mary");
            employees.add("David");
            employees.add("Sarah");
            employees.add("Peter");

        ArrayList <Integer> salaries = new ArrayList<>();
            salaries.add(150000);
            salaries.add(250000);
            salaries.add(80000);
            salaries.add(180000);
            salaries.add(300000);

            
            for(int i = 0; i < employees.size(); i++){
                System.out.println("========== MONTHLY PAYROLL ==========");
                System.out.println("Employee: " + employees.get(i).toUpperCase());
                int salary = salaries.get(i);
                System.out.println("Basic Salary: " + salary);
                System.out.println("Bonus: " + calculateBonus(salary));
                totalSalary = calculateBonus(salary) + salary;
                System.out.println("Total Salary:" + totalSalary);
            }
            
                

    }

    static int calculateBonus(int salary){
        if (salary < 100000) {
            return 0;
        } else if (salary < 200000) {
            return (int) (salary * 0.05);
        
        } else {
            return (int) (salary * 0.10);
        }
    }
}

