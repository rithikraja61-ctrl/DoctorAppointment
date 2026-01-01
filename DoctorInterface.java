public interface DoctorInterface {
    public String getAppointmentId();
    public void setAppointmentId(String appointmentId);
    public void bookAppointment();
    public int getFee();
    public void setFee(int fee);
    public PatientInterface getPatient();
    public void setPatient(PatientInterface patient);
}



