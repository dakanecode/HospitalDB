package model;

import java.util.Date;

public class Appointment {
    private int id;
    private int patientId;
    private int doctorId;
    private String dateTime;
    private String status;
    private String reason;

    public Appointment(int patientId, int doctorId, String dateTime, String status,String reason){
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.dateTime = dateTime;
        this.status = status;
        this.reason = reason;
    }
    public Appointment(int id, int patientId, int doctorId,String dateTime,String status, String reason){
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.dateTime = dateTime;
        this.status = status;
        this.reason = reason;
    }

    public int getId(){return id;}
    public int getPatientId(){return patientId;}
    public int getDoctorId(){return doctorId;}
    public String getDateTime(){return dateTime;}
    public String getReason(){return reason;}
    public String getStatus(){return status;}

    @Override
    public String toString(){
        return "Appointment{id=" + id +
                " , patientId=" + patientId +
                " , doctorId=" + doctorId +
                " , dateTime='" + dateTime +
                ", reason='" + reason + "'" +
                ", status='" + status + "'" + "}";
    }
}
