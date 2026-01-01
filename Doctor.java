public class Doctor implements DoctorInterface{

        private String appointmentId;
        private int fee;
        private PatientInterface patient;


        public String getAppointmentId() {
            return appointmentId;
        }

        public void setAppointmentId(String appointmentId) {
            this.appointmentId = appointmentId;
        }


        public void bookAppointment()
        {
            System.out.print("Appointment Booked for :");
            System.out.print(patient.getSymptoms());
        }

    public int getFee() {
        return fee;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }

    public PatientInterface getPatient() {
        return patient;
    }

    public void setPatient(PatientInterface patient) {
        this.patient = patient;
    }
}

