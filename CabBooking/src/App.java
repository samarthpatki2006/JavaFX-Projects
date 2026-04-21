import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
class CustomerNotFoundException extends Exception{

    public CustomerNotFoundException() {
        super("Customer with given id does not exist");
    }
    
}
class RideNotFoundException extends Exception{

    public RideNotFoundException() {
        super("Ride with given details not found");
    }
    
}
class NoDriverAvailableException extends Exception{

    public NoDriverAvailableException() {
        super("No driver is available at the moment");
    }
    
}

class Customer{
    int id;
    String name;
    String ph;
    public Customer(int id,String name,String ph) {
        this.id=id;
        this.name=name;
        this.ph=ph;
    }
}
class Driver{
    int id;
    String name;
    String vehicleNo;
    boolean isAvailable;
    Driver(int id,String name,String vehicleNo){
        this.id=id;
        this.name=name;
        this.vehicleNo=vehicleNo;
        this.isAvailable=true;
    }
}
class Ride{
    Customer customer;
    Driver driver;
    String source;
    String destination;
    float fare;
    boolean isCompleted;
    Ride(Customer customer,Driver driver,String source,String destination,float fare){
        this.customer=customer;
        this.driver=driver;
        this.source=source;
        this.destination=destination;
        this.fare=fare;
        isCompleted=false;
    }
}
public class App extends Application{

    ArrayList<Customer> customers=new ArrayList<>();
    ArrayList<Driver> drivers=new ArrayList<>();
    ArrayList<Ride> rides=new ArrayList<>();

    public void start(Stage stage){
        
        //Register customer
        Label title1=new Label("\nCustomer Management");
        Label subTitle1=new Label("\nRegister Customer");
        TextField idTxt=new TextField();
        idTxt.setPromptText("Enter customer id");

        TextField nameTxt=new TextField();
        nameTxt.setPromptText("Enter customer name");

        TextField phTxt=new TextField();
        phTxt.setPromptText("Enter customer phone no");

        Button registerBtn=new Button("Register");

        Label registerStatus=new Label();

        Label subTitle2=new Label("View Customer Details");
        Button viewAllCustBtn=new Button("View All Customers");
        Label viewAllCustStatus=new Label();

        TextArea op1=new TextArea();
        registerBtn.setOnAction(e->{
            int id=Integer.parseInt(idTxt.getText());
            String name=nameTxt.getText();
            String ph=phTxt.getText();

            Customer customer=new Customer(id, name, ph);

            customers.add(customer);

            registerStatus.setText("Customer registered successfully.");

            idTxt.setText("");
            nameTxt.setText("");
            phTxt.setText("");
        });

        viewAllCustBtn.setOnAction(e->{
            String output="";

            for(Customer c:customers){
                output+="Id: "+c.id+" Name: "+c.name+" Phone: "+c.ph+"\n";
            }
            if(customers.size()==0){
                op1.setText("No Customers Found");
            }
            else{
                op1.setText(output);
            }
            viewAllCustStatus.setText("Customer Records Fetched successfully.");
        });

        VBox layout1=new VBox();
        layout1.getChildren().addAll(title1,subTitle1,idTxt,nameTxt,phTxt,registerBtn,registerStatus,subTitle2,viewAllCustBtn,viewAllCustStatus,op1);

        ScrollPane scrollable1=new ScrollPane();
        scrollable1.setContent(layout1);

// ------------------------------------------------------------------------------------------


        Label title2=new Label("Driver Management");
        Label subTitle3=new Label("\nAdd Drivers");

        TextField driverIdTxt=new TextField();
        driverIdTxt.setPromptText("Enter driver id");

        TextField driverNameTxt=new TextField();
        driverNameTxt.setPromptText("Enter driver name");

        TextField vehicleNoTxt=new TextField();
        vehicleNoTxt.setPromptText("Enter vehicle no");

        Button addDiverBtn=new Button("Add Driver");
        Label driverRegStatus=new Label();

        Label subTitle4=new Label("\nView All Drivers");
        Button viewAllDriverBtn=new Button("View All Drivers");

        Label viewAllDriverStatus=new Label();

        TextArea op2=new TextArea();

        addDiverBtn.setOnAction(e->{
            int id=Integer.parseInt(driverIdTxt.getText());
            String name=driverNameTxt.getText();
            String vehicleNo=vehicleNoTxt.getText();

            Driver driver=new Driver(id,name,vehicleNo);
            drivers.add(driver);
            driverIdTxt.setText("");
            driverNameTxt.setText("");
            vehicleNoTxt.setText("");
            driverRegStatus.setText("Driver Registered.");
        });
        viewAllDriverBtn.setOnAction(e->{
            String output="";
            for(Driver d:drivers){
                output+="Id: "+d.id+" Name: "+d.name+" Vehicle No: "+d.vehicleNo+" Is Available: "+d.isAvailable+"\n";
            }
            if(drivers.size()==0){
                op2.setText("No Driver Records Found.");
            }
            else{
                op2.setText(output);
            }
            viewAllDriverStatus.setText("Driver Records Fetched Successfully.");
        });


        VBox layout2=new VBox();
        layout2.getChildren().addAll(title2,subTitle3,driverIdTxt,driverNameTxt,vehicleNoTxt,addDiverBtn,driverRegStatus,subTitle4,viewAllDriverBtn,viewAllDriverStatus,op2);

        ScrollPane scrollable2=new ScrollPane();
        scrollable2.setContent(layout2);
//-------------------------------------------------------------------------------------------------------------------------

        Label title3=new Label("\nRide Management");
        Label subTitle5=new Label("\nBook Or Cancel A Ride");

        TextField rideCid=new TextField();
        rideCid.setPromptText("Enter customer id");

        TextField rideSource=new TextField();
        rideSource.setPromptText("Enter source: ");

        TextField rideDest=new TextField();
        rideDest.setPromptText("Enter destination");

        Button bookRideBtn=new Button("Book Ride");
        Button cancelRideBtn=new Button("Cance Ride");
        Label bookingStatus=new Label();

        bookRideBtn.setOnAction(e->{
            int cid=Integer.parseInt(rideCid.getText());
            String source=rideSource.getText();
            String destination=rideDest.getText();
            Customer customer=null;
            Driver driver=null;
            rideCid.setText("");
            rideSource.setText("");
            rideDest.setText("");
            int flag=0;
            try {
                for(Customer c:customers){
                    if(c.id==cid){
                        flag=1;
                        customer=c;
                        break;
                    }
                }
                if(flag==0){
                    throw new CustomerNotFoundException();
                }
                flag=0;
                for(Driver d:drivers){
                    if(d.isAvailable==true){
                        driver=d;
                        d.isAvailable=false;
                        flag=1;
                        break;
                    }
                }
                if(flag==0){
                    throw new NoDriverAvailableException();
                }
                Ride ride=new Ride(customer, driver, source, destination,1000);
                rides.add(ride);
                bookingStatus.setText("Booking Confirmed");
            } catch (Exception e3) {
                System.out.println(e3);
                bookingStatus.setText(e3.getMessage());
            }
        });
        cancelRideBtn.setOnAction(e->{
            int cid=Integer.parseInt(rideCid.getText());
            String source=rideSource.getText();
            String destination=rideDest.getText();
            rideCid.setText("");
            rideSource.setText("");
            rideDest.setText("");
            int flag=0;
            try {
                for(int i=0;i<rides.size();i++){
                Ride r=rides.get(i);
                    if(r.customer.id==cid && r.source.equals(source) && r.destination.equals(destination)){
                        rides.remove(i);
                        flag=1;
                        break;
                    }
                }
                if(flag==0){
                    throw new RideNotFoundException();
                }
                bookingStatus.setText("Ride cancelled.");
            } catch (Exception e1) {
                System.out.println(e1);
                bookingStatus.setText("Cancellation Failed");
            }
            
        });


        Label subTitle6=new Label("\nView All Rides");
        Button viewAllRidesBtn=new Button("View All Rides");
        Label viewAllRidesStatus=new Label();
        TextArea op3=new TextArea();

        viewAllRidesBtn.setOnAction(e->{
            String output="";
            for(Ride r:rides){
                output+=" Customer Id: "+r.customer.id+" Customer Name: "+r.customer.name+" Driver Id: "+r.driver.id+" Driver Name: "+r.driver.name+" Vehicle: "+r.driver.vehicleNo+" Source: "+r.source+" Destination: "+r.destination+" Fare: "+r.fare+" Status: "+r.isCompleted+"\n";
            }
            if(rides.size()==0){
                op3.setText("No rides found");
            }
            else{
                op3.setText(output);
            }
            viewAllRidesStatus.setText("Ride Records fetched successfully.");
        });

        Label subTitle7=new Label("\nComplete A Ride");
        TextField rideCompletedId=new TextField();
        rideCompletedId.setPromptText("Enter driver id");
        Button completeRideBtn=new Button("Mark Completed");
        Label completionStLabel=new Label();
        completeRideBtn.setOnAction(e->{
            try {
                int did=Integer.parseInt(rideCompletedId.getText());
                rideCompletedId.setText("");
                int flag=0;

                for(int i=0;i<rides.size();i++){
                    Ride ride=rides.get(i);
                    if(ride.driver.id==did && ride.isCompleted==false){
                        ride.isCompleted=true;
                        ride.driver.isAvailable=true;
                        flag=1;
                        break;
                    }
                }
                if(flag==0){
                    throw new RideNotFoundException();
                }
                completionStLabel.setText("Ride completed.");
            } catch (Exception e2) {
                System.err.println(e2);
                completionStLabel.setText("Ride completion failed");
            }
        });
        
        VBox layout3=new VBox();
        layout3.getChildren().addAll(title3,subTitle5,rideCid,rideSource,rideDest,bookRideBtn,cancelRideBtn,bookingStatus,subTitle6,viewAllRidesBtn,viewAllRidesStatus,op3,subTitle7,rideCompletedId,completeRideBtn,completionStLabel);

        ScrollPane scrollable3=new ScrollPane();
        scrollable3.setContent(layout3);

//-------------------------------------------------------------------------------------------------------------------------
        TabPane tabPane=new TabPane();
        tabPane.getTabs().addAll(
            new Tab("Customer Management",scrollable1),
            new Tab("Driver Management",scrollable2),
            new Tab("Ride Management",scrollable3)
        );
        Scene scene=new Scene(tabPane,400,400);
        stage.setTitle("Cab Booking Platform");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) throws Exception {
        launch();
    }
}
