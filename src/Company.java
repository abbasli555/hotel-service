public class Company {
    private Employee[] employees;
    static int totalEmployees;

    public Company(int capacity) {
        employees = new Employee[capacity];
        totalEmployees = 0;
    }

    public void addEmployee(Employee employee) {
        if (totalEmployees < employees.length) {
            employees[totalEmployees] = employee;
            totalEmployees++;
        } else {
            System.out.println("İşçi limiti dolub!");
        }
    }

    public void listEmployees() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Şirkət İşçiləri ===\n");

        for (int i = 0; i < totalEmployees; i++) {
            sb.append(i + 1).append(". ");
            sb.append("ID: ").append(employees[i].getId())
                    .append(", Ad: ").append(employees[i].getName())
                    .append(", Maaş: ")
                    .append(String.format("%.2f", employees[i].getSalary()))
                    .append("\n");
        }

        System.out.println(sb.toString());
    }
}
