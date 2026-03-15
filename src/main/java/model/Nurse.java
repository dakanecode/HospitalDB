package model;

public class Nurse {
    private int id;
    private String name;
    private String assigned_ward;
    private String department;
    private String shift;
    private double salary;
    private int years_experience;
    private boolean active;

    // constructor: no id
    public Nurse(String name,String assigned_ward, String department, String shift,double salary, int years_experience, boolean active){
        this.name = name;
        this.assigned_ward = assigned_ward;
        this.department = department;
        this.shift = shift;
        this.salary = salary;
        this.years_experience = years_experience;
        this.active = active;
    }

    // constructor loaded from db
    public Nurse(int id,String name,String assigned_ward, String department, String shift,double salary, int years_experience, boolean active){
        this.id = id;
        this.name = name;
        this.assigned_ward = assigned_ward;
        this.department = department;
        this.shift = shift;
        this.salary = salary;
        this.years_experience = years_experience;
        this.active = active;
    }

    // getters
    public int getId(){return id;}
    public String getName(){return name;}
    public String getAssigned_ward(){return assigned_ward;}
    public String getDepartment(){return department;}
    public String getShift(){return shift;}
    public double getSalary(){return salary;}
    public int getYearsExperience(){return years_experience;}
    public boolean isActive(){return active;}

    // Override
    public String toString() {
        return "Nurse{id=" + id + ", name='" + name + "'" +
                ", assigned ward='" + assigned_ward + "'" +
                ", department='" + department + "'" +
                ", shift='" + shift + "'" + ", salary=" + salary + ", years_experience=" + years_experience + ",isActive=" + active + "}";
    }

}

