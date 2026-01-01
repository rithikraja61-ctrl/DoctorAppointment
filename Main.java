/*Next Problem Statement!!


        🏥 *Assignment: Doctor Appointment System*

        *3 Entities:* Patient, GeneralDoctor, SpecialistDoctor

─────────────────
        *VERSION 1: Basic*
        ─────────────────

        *Patient*
        • Knows: symptoms, doctorType (from INPUT via Scanner)
• Unknown: appointmentId, consultationFee
• Default Constructor (empty)

*GeneralDoctor & SpecialistDoctor*
        • Knows: appointmentId, consultationFee (Constructor with params)
• Unknown: symptoms
• Default Constructor (empty)

*Method:*
        • bookAppointment()
  - No params (gets symptoms from patient reference)
  - No return
        - Modifies consultationFee (General: 200, Specialist: 500)
  - Prints "Appointment Booked for: " + symptoms

─────────────────
        *Main Logic V1:*
        ─────────────────

Patient1 → Create Empty Patient
→ Take symptoms from INPUT (Scanner)
→ Take doctorType from INPUT (Scanner)
→ set symptoms
→ set doctorType
Patient2 → Create Empty Patient
→ Take symptoms from INPUT (Scanner)
→ Take doctorType from INPUT (Scanner)
→ set symptoms
→ set doctorType
if (patient1 is GENERAL)
Create Known GeneralDoctor with patient1 reference
share address of doctor to patient1
perform bookAppointment
print patient1.getGeneralDoctor().getFee()
if (patient1 is SPECIALIST)
Create Known SpecialistDoctor with patient1 reference
share address of doctor to patient1
perform bookAppointment
print patient1.getSpecialistDoctor().getFee()
(Same logic for patient2)



        ─────────────────
        *VERSION 2: Association*
        ─────────────────

        *Patient Changes:*
        • Remove: appointmentId, consultationFee
• Add: generalDoctor variable (getter/setter)
• Add: specialistDoctor variable (getter/setter)

*GeneralDoctor Changes:*
        • Remove: symptoms
• Add: patient variable (getter/setter)
• Access symptoms via: patient.getSymptoms()

*SpecialistDoctor Changes:*
        • Remove: symptoms
• Add: patient variable (getter/setter)
• Access symptoms via: patient.getSymptoms()

─────────────────
        *Expected Input:*
        ─────────────────

Enter symptoms for Patient 1:
Fever
Enter doctor type for Patient 1:
General
Enter symptoms for Patient 2:
Heart Pain
Enter doctor type for Patient 2:
Specialist


─────────────────
        *Expected Output:*
        ─────────────────
Appointment Booked for: Fever
PATIENT1:
Consultation Fee: 200 | AppointmentId: A101
Appointment Booked for: Heart Pain
PATIENT2:
Consultation Fee: 500 | AppointmentId: A202

 */
import java.util.Scanner;
public class Main {
    public static void main(String args[])
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter symptoms for Patient 1 :");
     String symptoms1=sc.nextLine();
     System.out.println("Enter doctor type for Patient :");
     String doctor1=sc.nextLine();
     PatientInterface p1=new Patient(symptoms1,doctor1);
     System.out.println("Enter symptoms for Patient 1 :");
     String symptoms2=sc.nextLine();
     System.out.println("Enter doctor type for Patient :");
     String doctor2=sc.nextLine();
     PatientInterface p2=new Patient(symptoms2,doctor2);
     if(p1.getDoctorType().equals("General"))
     {

         DoctorInterface gd=new GeneralDoctor("A101",200);
         gd.setPatient(p1);
         p1.setGeneralDoctor(gd);
         gd.bookAppointment();
         System.out.println("\nPATIENT1:");
         System.out.println("Consultation Fee  :");
         System.out.println(p1.getGeneralDoctor().getFee());
         System.out.println("Appointment Id :");
         System.out.println(p1.getGeneralDoctor().getAppointmentId());
     }
     else{
         DoctorInterface sd=new SpecialistDoctor("A101",500);
         sd.setPatient(p1);
         p1.setSpecialistDoctor(sd);
         sd.bookAppointment();
         System.out.println("\nPATIENT1:");
         System.out.println("Consultation Fee  :");
         System.out.println(p1.getSpecialistDoctor().getFee());
         System.out.println("Appointment Id :");
         System.out.println(p1.getSpecialistDoctor().getAppointmentId());
     }
        if(p2.getDoctorType().equals("General"))
        {
            DoctorInterface gd=new GeneralDoctor("A102",200);
            gd.setPatient(p2);
            p2.setGeneralDoctor(gd);
            gd.bookAppointment();
            System.out.println("\nPATIENT2:");
            System.out.println("Consultation Fee  :");
            System.out.println(p2.getGeneralDoctor().getFee());
            System.out.println("Appointment Id :");
            System.out.println(p2.getGeneralDoctor().getAppointmentId());
        }
        else{
            DoctorInterface sd=new SpecialistDoctor("A102",500);
            sd.setPatient(p2);
            p2.setSpecialistDoctor(sd);
            sd.bookAppointment();
            System.out.println("\nPATIENT2:");
            System.out.println("Consultation Fee  :");
            System.out.println(p2.getSpecialistDoctor().getFee());
            System.out.println("Appointment Id :");
            System.out.println(p2.getSpecialistDoctor().getAppointmentId());
        }
    }
    }

