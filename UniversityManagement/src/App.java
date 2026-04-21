import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import javafx.application.Application;
import javafx.stage.*;
import javafx.scene.control.Button;
import javafx.scene.*;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
class AllFieldsRequiredException extends Exception{

    public AllFieldsRequiredException() {
        super("All the fields are required");
    }
    
}
class StudentNotRegisteredForCourse extends Exception{

    public StudentNotRegisteredForCourse() {
        super("Student Not Registered for the course or record not found in enrollments");
    }
    
}

class StudentNotFoundException extends Exception{

    public StudentNotFoundException() {
        super("Student with given id does not exist");
    }
    
}
class CourseAlreadyExistsException extends Exception{

    public CourseAlreadyExistsException() {
        super("Course already exists");
    }
    
}
class CourseNotFoundException extends Exception{

    public CourseNotFoundException() {
        super("Course with given id does not exist");
    }
    
}
class StudentAlreadyRegisteredForCourse extends Exception{

    public StudentAlreadyRegisteredForCourse() {
        super("Student has already registered for an course");
    }
    
}
class Course{
    String course_id;
    String course_name;
    public Course(String course_id,String course_name) {
        this.course_id=course_id;
        this.course_name=course_name;
    }

}
class Student{
    int id;
    String name;
    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
}
public class App extends Application{

    ArrayList<Student> students=new ArrayList<>();
    ArrayList<Course> courses=new ArrayList<>();
    HashMap<Student, Course> enrollments=new HashMap<>();


    @Override
    public void start(Stage stage){

        Label subtitle1=new Label("Add Courses");
        TextField cidTxt=new TextField();
        cidTxt.setPromptText("Enter course id: ");

        TextField cnameTxt=new TextField();
        cnameTxt.setPromptText("Enter course name");

        Button addBtn=new Button("Add Course");

        Label addCourseStatus=new Label();
        addBtn.setOnAction(e->{
            try {
                String cid=cidTxt.getText();
                String cname=cnameTxt.getText();
                if(cidTxt.getText().trim().length()==0 || cnameTxt.getText().trim().length()==0)
                    throw new AllFieldsRequiredException();

                for(Course c:courses){
                    if(c.course_id.equals(cid)){
                        throw new CourseAlreadyExistsException();
                    }
                }
                Course course=new Course(cid,cname);
                courses.add(course);
                FileWriter fw=new FileWriter("Courses.txt",true);
                fw.write(course.course_id+","+course.course_name+"\n");
                fw.close();
                addCourseStatus.setText("Course added successfully");
            } catch (Exception e1) {
                addCourseStatus.setText("Course addition failed: "+e1.getMessage());
            }
            cidTxt.setText("");
            cnameTxt.setText("");
        });

        Label subtitle2=new Label("\nView All Courses\n");
        Button viewAllCoursesBtn=new Button("View All");
        Label viewAllStatus=new Label();

        TextArea op1=new TextArea();
        
        viewAllCoursesBtn.setOnAction(e->{
            String output="";
            for(Course c:courses){
                output+="Course Id: "+c.course_id+" Title: "+c.course_name+"\n";
            }
            if(courses.size()==0){
                op1.setText("No records found");
            }
            else{
                op1.setText(output);
            }
            viewAllStatus.setText("Records Fetched Successfully");
        });
        
        VBox layout1=new VBox();
        layout1.getChildren().addAll(subtitle1,cidTxt,cnameTxt,addBtn,addCourseStatus,subtitle2,viewAllCoursesBtn,viewAllStatus,op1);

        ScrollPane scrollPane1=new ScrollPane();
        scrollPane1.setContent(layout1);


        Label subttitle3=new Label("Register Students");
        TextField sidTxt=new TextField();
        sidTxt.setPromptText("Enter student id");

        TextField snameTxt=new TextField();
        snameTxt.setPromptText("Enter student name: ");

        Button registerBtn=new Button("Register");
        Label registerStatus=new Label();
        registerBtn.setOnAction(e->{
            try {
                if(sidTxt.getText().trim().length()==0 || snameTxt.getText().length()==0 ){
                    throw new AllFieldsRequiredException();
                }
                int sid=Integer.parseInt(sidTxt.getText());
                String sname=snameTxt.getText();

                sidTxt.setText("");
                snameTxt.setText("");

                Student student=new Student(sid,sname);
                students.add(student);
                FileWriter fw=new FileWriter("Students.txt",true);
                fw.write(student.id+","+student.name+"\n");
                fw.close();
                registerStatus.setText("Student registered successfully");

            } catch (Exception e1) {
                registerStatus.setText("Student Register Failed: "+e1.getMessage());
            }
        });

        Label subttitle4=new Label("\nView All Students");
        Button viewAllStudBtn=new Button("View All Students");
        Label viewAllStudStatus=new Label();
        TextArea op2=new TextArea();

        viewAllStudBtn.setOnAction(e->{
            String output="";
            for(Student s:students){
                output+="Id: "+s.id+" Name: "+s.name+"\n";
            }
            viewAllStudStatus.setText("Data fetched");
            if(students.isEmpty()){
                op2.setText("No records found");
            }
            else{
                op2.setText(output);
            }
        });
        VBox layout2=new VBox();
        layout2.getChildren().addAll(subttitle3,sidTxt,snameTxt,registerBtn,registerStatus,subttitle4,viewAllStudBtn,viewAllStatus,op2);

        ScrollPane scrollPane2=new ScrollPane();
        scrollPane2.setContent(layout2);


//------------------------------------------------------------------------------------------

        Label subtitle5=new Label("\nEnroll Student In A Course");

        TextField eSidTxt=new TextField();
        eSidTxt.setPromptText("Enter student id");

        TextField eCidTxt=new TextField();
        eCidTxt.setPromptText("Enter course id");

        Button enrollButton=new Button("Enroll");
        Label enrollmentStatus=new Label();

        enrollButton.setOnAction(e->{
            try {
                if(eSidTxt.getText().trim().equals("") || eCidTxt.getText().trim().equals("")){
                    throw new AllFieldsRequiredException();
                }
                int esid=Integer.parseInt(eSidTxt.getText());
                String ecid=eCidTxt.getText();
                eSidTxt.setText("");
                eCidTxt.setText("");
                Student enrolledStudent=null;
                Course enrolledCourse=null;
                for(Student s:students){
                    if(s.id==esid){
                        enrolledStudent=s;
                        break;
                    }
                }
                for(Course c:courses){
                    if(c.course_id.equals(ecid)){
                        enrolledCourse=c;
                        break;
                    }
                }
                if(enrolledStudent==null){
                    throw new StudentNotFoundException();
                }
                if(enrolledCourse==null){
                    throw new CourseNotFoundException();
                }
                if(enrollments.containsKey(enrolledStudent)){
                    throw new StudentAlreadyRegisteredForCourse();
                }
                enrollments.put(enrolledStudent, enrolledCourse);
                FileWriter fw=new FileWriter("Enrollments.txt",true);
                fw.write(enrolledStudent.id+","+enrolledStudent.name+","+enrolledCourse.course_id+","+enrolledCourse.course_name+"\n");
                fw.close();
                enrollmentStatus.setText("Enrollment Successfull");
            } catch (Exception e1) {
                enrollmentStatus.setText("Enrollment Failed: "+e1.getMessage());
            }
        });
//-------------------------------------------------------------------------------------------------------------------------
        Label subtitle6=new Label("\nView All Enrollments");
        Button viewAllEnrollBtn=new Button("View All Enrollments");
        Label viewAllEnrollStatus=new Label();
        TextArea op3=new TextArea();

        viewAllEnrollBtn.setOnAction(e->{
            String output="";
            for(Student s:enrollments.keySet()){
                Course c=enrollments.get(s);
                output+="Student Id: "+s.id+" Name: "+s.name+" Course Id: "+c.course_id+" Title: "+c.course_name+"\n";
            }
            if(enrollments.size()==0){
                op3.setText("No enrollments found");
            }
            else{
                op3.setText(output);
            }
            viewAllEnrollStatus.setText("Enrollment data fetched.");
        });
//-------------------------------------------------------------------------------------------------------------------------
        Label subtitle7=new Label("\nCancel Enrollment");

        TextField cSidTxt=new TextField();
        cSidTxt.setPromptText("Enter student id");

        TextField cCidTxt=new TextField();
        cCidTxt.setPromptText("Enter course id");

        Button cancelButton=new Button("Cancel Enrollment");
        Label cancelStatus=new Label();

        cancelButton.setOnAction(e->{
            try {
                if(eSidTxt.getText().trim().equals("") || eCidTxt.getText().trim().equals("")){
                    throw new AllFieldsRequiredException();
                }
                int esid=Integer.parseInt(cSidTxt.getText());
                String ecid=cCidTxt.getText();
                Student enrolledStudent=null;
                Course enrolledCourse=null;
                for(Student s:students){
                    if(s.id==esid){
                        enrolledStudent=s;
                        break;
                    }
                }
                for(Course c:courses){
                    if(c.course_id.equals(ecid)){
                        enrolledCourse=c;
                        break;
                    }
                }
                if(enrolledStudent==null){
                    throw new StudentNotFoundException();
                }
                if(enrolledCourse==null){
                    throw new CourseNotFoundException();
                }
                if(!enrollments.containsKey(enrolledStudent)){
                    throw new StudentNotRegisteredForCourse();
                }
                if(!enrollments.get(enrolledStudent).course_id.equals(ecid)){
                    throw new StudentNotRegisteredForCourse();
                }
                enrollments.remove(enrolledStudent);
                cancelStatus.setText("Enrollment Deletion  Successfull");
            } catch (Exception e1) {
                cancelStatus.setText("Enrollment Failed: "+e1.getMessage());
            }
        });

        VBox layout3=new VBox();
        layout3.getChildren().addAll(subtitle5,eSidTxt,eCidTxt,enrollButton,enrollmentStatus,subtitle6,viewAllEnrollBtn,viewAllEnrollStatus,op3,subtitle7,cSidTxt,cCidTxt,cancelButton,cancelStatus);
        ScrollPane scrollPane3=new ScrollPane();
        scrollPane3.setContent(layout3);


        TabPane tabPane=new TabPane();
        tabPane.getTabs().addAll(
            new Tab("Course Management",scrollPane1),
            new Tab("Student Management",scrollPane2),
            new Tab("Course Enrollments",scrollPane3)
        );

        Scene scene=new Scene(tabPane,400,400);
        stage.setTitle("Student Management");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) throws Exception {
        launch();
    }
}
