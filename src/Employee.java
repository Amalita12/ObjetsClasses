public class Employee {
    String name;
    double salary;
    public Employee (String name,double salary){
        this.name= name;
        this.salary=salary;

    }
    public double annualSalary(){
        return salary = salary*12;
    }
    public void displaysalary(){
        System.out.println("salary mensuel\t "+salary+ " salaire annuel\t "+annualSalary());
    }

}
