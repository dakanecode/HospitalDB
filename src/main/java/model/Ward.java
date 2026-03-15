package model;

public class Ward {
    private int id;
    private String wardName;
    private String wardType;
    private int capacity;
    private int currentOccupany;
    private String department;
    private boolean active;

    public Ward(String wardName,String wardType, int capacity, int currentOccupany, String department, boolean active){
        this.wardName = wardName;
        this.wardType = wardType;
        this.capacity = capacity;
        this.currentOccupany = currentOccupany;
        this.department = department;
        this.active = active;
    }

    public Ward(int id,String wardName,String wardType, int capacity, int currentOccupany, String department, boolean active){
        this.id = id;
        this.wardName = wardName;
        this.wardType = wardType;
        this.capacity = capacity;
        this.currentOccupany = currentOccupany;
        this.department = department;
        this.active = active;
    }

    public int getId(){return id;}
    public String getWardName(){return wardName;}
    public String getWardType(){return wardType;}
    public int getCapacity(){return capacity;}
    public int getCurrentOccupany(){return currentOccupany;}
    public String getDepartment(){return department;}
    public boolean isActive(){return active;}


    @Override
    public String toString(){
        return "Ward{id=" + id +
        ", ward Name='" + wardName + "'" +
        ", ward Type='" + wardType + "'" +
    ", capacity=" + capacity +
    ", current Occupancy=" + currentOccupany +
    ", department='" + department + "'" +
    ", active=" + active + "}";
    }
}
