package dec8;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;


class PatientNotFoundException extends Exception {
	public PatientNotFoundException(String message){
		super(message);
	}
}

class DuplicatePatientException extends Exception {
	public DuplicatePatientException(String message){
		super(message);
	}
}
class InvalidAgeException extends Exception {
	public InvalidAgeException(String message){
		super(message);
	}
}
class InvalidFeeException extends Exception {
	public InvalidFeeException(String message){
		super(message); 
	}
}

class Patient {
	int PatientId;
	String PatientName;
	int Age;
	String Gender;
	String Disease;
	String DoctorName;
	double ConsultationFee;
	
	public Patient(int patientId, String patientName, int age, String gender, String disease, String doctorName,
			double consultationFee) {
		super();
		PatientId = patientId;
		PatientName = patientName;
		Age = age;
		Gender = gender;
		Disease = disease;
		DoctorName = doctorName;
		ConsultationFee = consultationFee;
	}
	
	void display() {
		System.out.println("Patient ID: "+PatientId);
		System.out.println("Patient Name: "+PatientName);
		System.out.println("Age: "+Age);
		System.out.println("Gender: "+Gender);
		System.out.println("Disease: "+Disease);
		System.out.println("Doctor name: "+DoctorName);
		System.out.println("Consultation Fee: "+ConsultationFee);
		System.out.println("------------------------");
		
	}
	
}

public class HospitalManagementSystem {
	
	static HashMap<Integer,Patient> patients = new HashMap<>();
	
	static Scanner sc = new Scanner(System.in);
	
	
	static void addPatient() throws DuplicatePatientException, InvalidFeeException, InvalidAgeException{
		
		System.out.println("Enter Patient Id: ");
		int id=sc.nextInt();
		sc.nextLine();
	      if (patients.containsKey(id)) {
	            throw new DuplicatePatientException("Patient ID already exists!");
	        }
	      
	      System.out.println("Enter Patient Name: ");
	      String name= sc.nextLine();
	      
	      System.out.println("Enter Patient Age: ");
	      int age=sc.nextInt();
	      
	      if(age<=0) {
	    	  throw new InvalidAgeException("Age is invalid!");
	      }
	      sc.nextLine();
	      System.out.println("Enter Gender: ");
	      String gender=sc.nextLine();
	      
	      System.out.println("Enter Disease: ");
	      String disease=sc.nextLine();
	      
		  System.out.println("Enter Doctor name: ");
		  String doctor=sc.nextLine();
		
		  System.out.println("Enter Consultation Fee: ");
		  double fee=sc.nextDouble();
			
		  if (fee <= 0) {
	            throw new InvalidFeeException("Fee must be greater than zero!");
	        }
	      
	      Patient p =new Patient(id,name,age,gender,disease,doctor,fee);
	      patients.put(id, p);
	      
	      System.out.println("Patient data added successfully");
	}
	
	static void displayPatient() {
		if (patients.isEmpty()) {
            System.out.println("No patient found!");
            return;
        }

        for (Map.Entry<Integer, Patient> entry :
                patients.entrySet()) {

            entry.getValue().display();
        }
    }
	static void searchPatient() throws PatientNotFoundException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        if (!patients.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        patients.get(id).display();
    }
	
	//update record
	static void updatePatientDetails() throws PatientNotFoundException, InvalidFeeException,InvalidAgeException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
      
        if (!patients.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        Patient p = patients.get(id);

        System.out.print("Enter New Patient Name: ");
        String newName = sc.nextLine();

        System.out.print("Enter New Age: ");
        int newAge=sc.nextInt();
        
        if(newAge<=0) {
	    	  throw new InvalidAgeException("Age is invalid!");
	      }
        sc.nextLine();
        
	      System.out.println("Enter New Gender: ");
	      String newGender = sc.nextLine();
	      
	      System.out.println("Enter New Disease: ");
	      String newDisease = sc.nextLine();
	      
		  System.out.println("Enter Doctor name: ");
		  String newDoctorName = sc.nextLine();
		
		  System.out.println("Enter Consultation Fee: ");
		  double newFee = sc.nextDouble();
			
		  if(newFee <= 0) {
			    throw new InvalidFeeException("Fee must be greater than zero!");
			}
		
		p.PatientName = newName;
		p.Age = newAge;
		p.Gender=newGender;
		p.Disease=newDisease;
		p.DoctorName=newDoctorName;
		p.ConsultationFee=newFee;
		System.out.println(" Patient details updated successfully!");
		
	}

	
	static void deletePatient() throws PatientNotFoundException{
		System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
      
        if (!patients.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }
        patients.remove(id);

        System.out.println("patient record deleted successfully!");
	}
	
	
    static void searchByDoctor() {

        sc.nextLine();

        System.out.print("Enter Doctor name: ");
        String doctor = sc.nextLine();

        boolean found = false;
        

        for (Patient p : patients.values()) {

            if (p.DoctorName.equalsIgnoreCase(doctor)) {
                p.display();
                found = true;
             
            	}
          }
        if(!found) {
        	  System.out.println("No patients found for this doctor!");
        }
        }
    
    
    static void searchByDisease() {
    	sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease= sc.nextLine();
        boolean found = false;
        

        for (Patient p : patients.values()) {

            if (p.Disease.equalsIgnoreCase(disease)) {
                p.display();
                found = true;
             
            	}
          }
        if(!found) {
        	  System.out.println("No patients found for this disease!");
        }
        }
        
    
	public static void main(String[] args) {
		int ch=0;
		do {
			try {
				 System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
				 System.out.println("1. Add Patient");
	                System.out.println("2. Display All Patients");
	                System.out.println("3. Search Patient");
	                System.out.println("4. Update Patient");
	                System.out.println("5. Delete Patient");
	                System.out.println("6. Search By Doctor");
	                System.out.println("7. Search by Disease");
	                System.out.println("8.Exit");
	                System.out.println();
	                System.out.println("Enter Choice");
	                ch=sc.nextInt();
	                
	                switch(ch) {
	                case 1:addPatient();
	                break;
	                case 2:displayPatient();
	                break;
	                case 3:searchPatient();
	                break;
	                case 4:updatePatientDetails();
	                break;
	                case 5:deletePatient();
	                break;
	                case 6:searchByDoctor();
	                break;
	                case 7:searchByDisease();
	                break;
	                case 8:System.out.println("Thank you for using Hospital Management System!");
	                System.out.println("Exiting........");
	                	break;
	                	default:
	                		System.out.println("Wrong choice");
	                }
			}
			catch(PatientNotFoundException |
                    DuplicatePatientException |
                    InvalidFeeException | 
                    InvalidAgeException e){
				 System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            
			}
		}
		while(ch!=8);
	}

}
