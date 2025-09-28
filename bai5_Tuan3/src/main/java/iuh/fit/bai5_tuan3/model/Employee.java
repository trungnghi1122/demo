package iuh.fit.bai5_tuan3.model;

public class Employee {
    private int id;
    private String name;
    private double salary;
    private int departmentId;
    public Employee(){
        super();
    }
    public Employee(int id,String name,double salary,int deptId){
        this.id=id; this.name=name; this.salary=salary; this.departmentId=deptId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }
}
