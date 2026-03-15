package model;

public class Doctor {
    private int id;
    private String name;
    private String specialty;
    private String department;
    private double salary;
    private int yearsExperience;
    private boolean active;

    // new doctor...ni id
    public Doctor(String name, String specialty, String department, double salary, int yearsExperience, boolean active){
        this.name = name;
        this.specialty = specialty;
        this.department = department;
        this.salary = salary;
        this.yearsExperience = yearsExperience;
        this.active = active;
    }
    // construcotr: loaded from db
    public Doctor(int id,String name, String specialty, String department, double salary, int yearsExperience, boolean active){
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.department = department;
        this.salary = salary;
        this.yearsExperience = yearsExperience;
        this.active = active;
    }

    // getters for each of the above fields
    public int getId(){return id;}
    public String getName(){return name;}
    public String getSpecialty(){return specialty;}
    public String getDepartment(){return department;}
    public double getSalary(){return salary;}
    public int getYearsExperience(){return yearsExperience;}
    public boolean isActive(){return active;}

    @Override
    public String toString() {
        return "Doctor{ id=" + id +
                ", name='" + name + "'" +
                ", specialty='" + specialty + "'" +
                ", department='" + department + "'" +
                ", salary=" + salary +
                ", experience=" + yearsExperience +
                ", active=" + active + " }";
    }

}



















