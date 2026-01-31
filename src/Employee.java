public class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void increaseSalary(double percent) {
        salary += salary * percent / 100;
    }

    public void printInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id)
                .append(" | Ad: ").append(name)
                .append(" | Maaş: ")
                .append(String.format("%.2f", salary));

        System.out.println(sb.toString());
    }
}
