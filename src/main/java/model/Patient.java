package model;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String diagnosis;
    private boolean admitted;

    // Constructor — new patient (no id yet)
    public Patient(String name, int age,
                   String diagnosis, boolean admitted) {
        this.name      = name;
        this.age       = age;
        this.diagnosis = diagnosis;
        this.admitted  = admitted;
    }

    // Constructor — loaded from database (has id)
    public Patient(int id, String name, int age,
                   String diagnosis, boolean admitted) {
        this.id        = id;
        this.name      = name;
        this.age       = age;
        this.diagnosis = diagnosis;
        this.admitted  = admitted;
    }

    public int getId()           { return id; }
    public String getName()      { return name; }
    public int getAge()          { return age; }
    public String getDiagnosis() { return diagnosis; }
    public boolean isAdmitted()  { return admitted; }

    @Override
    public String toString() {
        return "Patient{id=" + id +
                ", name='"      + name      + "'" +
                ", age="        + age       +
                ", diagnosis='" + diagnosis + "'" +
                ", admitted="   + admitted  + "}";
    }
}
