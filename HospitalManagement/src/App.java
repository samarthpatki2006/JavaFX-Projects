import java.util.ArrayList;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.*;

class AppointmentNotFoundException extends Exception {
    public AppointmentNotFoundException() {
        super("Appointment does not exist");
    }
}

class PatientNotFoundException extends Exception {
    public PatientNotFoundException() {
        super("Patient with given id is not registered");
    }
}

class DoctorNotFoundException extends Exception {
    public DoctorNotFoundException() {
        super("Doctor with given id is not present");
    }
}

class Doctor {
    int id;
    String name;
    String deptName;

    Doctor(int id, String name, String deptName) {
        this.id = id;
        this.name = name;
        this.deptName = deptName;
    }
}

class Patient {
    int id;
    String name;
    int age;
    String gender;

    Patient(int id, String name, int age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
}

class Appointment {
    Doctor doctor;
    Patient patient;

    Appointment(Doctor doctor, Patient patient) {
        this.doctor = doctor;
        this.patient = patient;
    }
}

public class App extends Application {

    ArrayList<Patient> patients = new ArrayList<>();
    ArrayList<Doctor> doctors = new ArrayList<>();
    ArrayList<Appointment> appointments = new ArrayList<>();

    @Override
    public void start(Stage stage) {

        // -------------------- TAB 1: DOCTORS --------------------
        Label title1 = new Label("Add Doctor");

        TextField doctorId = new TextField();
        doctorId.setPromptText("Enter doctor id");

        TextField doctorName = new TextField();
        doctorName.setPromptText("Enter doctor name");

        TextField deptName = new TextField();
        deptName.setPromptText("Enter department name");

        Button addDoctorBtn = new Button("Add Doctor");
        Label addDocSuccess = new Label();

        TextArea op1 = new TextArea();
        op1.setMinHeight(60);

        addDoctorBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(doctorId.getText());
                String name = doctorName.getText();
                String dept = deptName.getText();

                doctors.add(new Doctor(id, name, dept));

                doctorId.clear();
                doctorName.clear();
                deptName.clear();

                addDocSuccess.setText("Doctor added successfully");
            } catch (Exception ex) {
                addDocSuccess.setText("Invalid input");
            }
        });

        Button viewAllDoctorsBtn = new Button("View All Doctors");
        viewAllDoctorsBtn.setOnAction(e -> {
            String output = "All Doctors\n";
            for (Doctor doc : doctors) {
                output += doc.id + " " + doc.name + " " + doc.deptName + "\n";
            }
            op1.setText(output);
        });

        VBox layout1 = new VBox(10, title1, doctorId, doctorName, deptName, addDoctorBtn, addDocSuccess, viewAllDoctorsBtn, op1);


        // -------------------- TAB 2: PATIENTS --------------------
        Label title2 = new Label("Register Patient");

        TextField patientIdTxt = new TextField();
        patientIdTxt.setPromptText("Enter patient id");

        TextField patientNameTxt = new TextField();
        patientNameTxt.setPromptText("Enter patient name");

        TextField ageTxt = new TextField();
        ageTxt.setPromptText("Enter age");

        TextField genderTxt = new TextField();
        genderTxt.setPromptText("Enter gender");

        Label patientSucc = new Label();

        Button addPatientBtn = new Button("Add Patient");
        Button viewAllPatientsBtn = new Button("View All Patients");

        TextArea op2 = new TextArea();
        op2.setMinHeight(60);

        addPatientBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(patientIdTxt.getText());
                String name = patientNameTxt.getText();
                int age = Integer.parseInt(ageTxt.getText());
                String gender = genderTxt.getText();

                patients.add(new Patient(id, name, age, gender));

                patientIdTxt.clear();
                patientNameTxt.clear();
                ageTxt.clear();
                genderTxt.clear();

                patientSucc.setText("Patient registered successfully");
            } catch (Exception ex) {
                patientSucc.setText("Invalid input");
            }
        });

        viewAllPatientsBtn.setOnAction(e -> {
            String output = "All Patients\n";
            for (Patient p : patients) {
                output += p.id + " " + p.name + " " + p.age + " " + p.gender + "\n";
            }
            op2.setText(output);
        });

        VBox layout2 = new VBox(10, title2, patientIdTxt, patientNameTxt, ageTxt, genderTxt, addPatientBtn, patientSucc, viewAllPatientsBtn, op2);


        // -------------------- TAB 3: APPOINTMENTS --------------------
        Label title3 = new Label("Book Appointment");

        TextField patientIdTxt1 = new TextField();
        patientIdTxt1.setPromptText("Enter patient id");

        TextField doctorIdTxt1 = new TextField();
        doctorIdTxt1.setPromptText("Enter doctor id");

        Label aptSuccLabel = new Label();

        TextArea op3 = new TextArea();
        op3.setMinHeight(60);

        Button bookAptBtn = new Button("Book Appointment");
        Button viewAllAptBtn = new Button("View All");
        Button cancelBtn = new Button("Cancel Appointment");

        bookAptBtn.setOnAction(e -> {
            try {
                int pid = Integer.parseInt(patientIdTxt1.getText());
                int did = Integer.parseInt(doctorIdTxt1.getText());

                Doctor aptDoctor = null;
                Patient aptPatient = null;

                for (Doctor d : doctors)
                    if (d.id == did) aptDoctor = d;

                if (aptDoctor == null) throw new DoctorNotFoundException();

                for (Patient p : patients)
                    if (p.id == pid) aptPatient = p;

                if (aptPatient == null) throw new PatientNotFoundException();

                appointments.add(new Appointment(aptDoctor, aptPatient));
                aptSuccLabel.setText("Appointment confirmed!");

            } catch (Exception ex) {
                aptSuccLabel.setText(ex.getMessage());
            }
        });

        viewAllAptBtn.setOnAction(e -> {
            String output = "All Appointments\n";
            for (Appointment a : appointments) {
                output += "Doctor: " + a.doctor.name +
                          " Dept: " + a.doctor.deptName +
                          " Patient: " + a.patient.name + "\n";
            }
            op3.setText(output);
        });

        cancelBtn.setOnAction(e -> {
            try {
                int pid = Integer.parseInt(patientIdTxt1.getText());
                int did = Integer.parseInt(doctorIdTxt1.getText());

                boolean removed = false;

                for (int i = 0; i < appointments.size(); i++) {
                    Appointment a = appointments.get(i);
                    if (a.patient.id == pid && a.doctor.id == did) {
                        appointments.remove(i);
                        removed = true;
                        break;
                    }
                }

                if (!removed) throw new AppointmentNotFoundException();

                aptSuccLabel.setText("Appointment cancelled");

            } catch (Exception ex) {
                aptSuccLabel.setText(ex.getMessage());
            }
        });

        VBox layout3 = new VBox(10, title3, patientIdTxt1, doctorIdTxt1, bookAptBtn, cancelBtn, aptSuccLabel, viewAllAptBtn, op3);


        // -------------------- TAB 4: SEARCH BY PID --------------------
        TextField pidField = new TextField();
        pidField.setPromptText("Enter patient id");

        TextArea op4 = new TextArea();

        Button searchPidBtn = new Button("Search");

        searchPidBtn.setOnAction(e -> {
            int pid = Integer.parseInt(pidField.getText());
            String output = "";

            for (Appointment a : appointments) {
                if (a.patient.id == pid) {
                    output += "Doctor: " + a.doctor.name +
                              " Dept: " + a.doctor.deptName + "\n";
                }
            }

            op4.setText(output.isEmpty() ? "No records found" : output);
        });

        VBox layout4 = new VBox(10, new Label("Search by Patient ID"), pidField, searchPidBtn, op4);


        // -------------------- TAB 5: SEARCH BY DID --------------------
        TextField didField = new TextField();
        didField.setPromptText("Enter doctor id");

        TextArea op5 = new TextArea();

        Button searchDidBtn = new Button("Search");

        searchDidBtn.setOnAction(e -> {
            int did = Integer.parseInt(didField.getText());
            String output = "";

            for (Appointment a : appointments) {
                if (a.doctor.id == did) {
                    output += "Patient: " + a.patient.name + "\n";
                }
            }

            op5.setText(output.isEmpty() ? "No records found" : output);
        });

        VBox layout5 = new VBox(10, new Label("Search by Doctor ID"), didField, searchDidBtn, op5);


        // -------------------- TABPANE --------------------
        TabPane tabPane = new TabPane();

        tabPane.getTabs().addAll(
            new Tab("Appointments", layout3),
            new Tab("Doctors", layout1),
            new Tab("Patients", layout2),
            new Tab("Search PID", layout4),
            new Tab("Search DID", layout5)
        );

        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Scene scene = new Scene(tabPane, 800, 500);

        stage.setScene(scene);
        stage.setTitle("Hospital Management System");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}