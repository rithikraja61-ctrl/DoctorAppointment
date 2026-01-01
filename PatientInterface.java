public interface PatientInterface {
    public String getSymptoms();
    public void setSymptoms(String symptoms);
    public String getDoctorType();
    public void setDoctorType(String doctorType);
    public DoctorInterface getGeneralDoctor();
    public void setGeneralDoctor(DoctorInterface generalDoctor);
    public DoctorInterface getSpecialistDoctor();
    public void setSpecialistDoctor(DoctorInterface specialistDoctor);
}

