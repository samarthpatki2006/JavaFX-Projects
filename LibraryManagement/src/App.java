import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
enum Category {
    FICTION, NON_FICTION, SCIENCE, TECHNOLOGY, HISTORY, BIOGRAPHY
};
class CustomException extends Exception{
    public CustomException(String msg) {
        super(msg);
    }
}
class Book <T>{
    T id;
    String name;
    String author;
    Category category;
    double price;
    Book(T id,String name,String author,Category category,double price){
        this.id=id;
        this.name=name;
        this.author=author;
        this.category=category;
        this.price=price;
    }
}
class User<T>{
    T id;
    String name;

    User(T id,String name){
        this.id=id;
        this.name=name;
    }
}
class Issued{
    User user;
    Book book;
    int days;
    double fine;
    public Issued(User user,Book book,int days,double fine) {
        this.user=user;
        this.book=book;
        this.days=days;
        this.fine=fine;
    }
}
public class App extends Application{
    ArrayList<User> users=new ArrayList<>();
    ArrayList<Book> books=new ArrayList<>();
    ArrayList<Issued> takes=new ArrayList<>();

    @Override
    public void start(Stage stage){
        //Add Books,Register User,Issue Books

        Label subtitle1=new Label("Add Books");
        TextField bidTxt=new TextField();
        bidTxt.setPromptText("Enter book id");

        TextField bnameTxt=new TextField();
        bnameTxt.setPromptText("Enter book name");

        TextField bauthTxt=new TextField();
        bauthTxt.setPromptText("Enter author");

        ComboBox<Category> catBox=new ComboBox<>();
        catBox.getItems().addAll(Category.values());
        catBox.setValue(Category.SCIENCE);

        TextField bpriceTxt=new TextField();
        bpriceTxt.setPromptText("Enter book price");

        Button addBtn=new Button("Add Book");

        addBtn.setOnAction(e->{
            try {
                String bid=bidTxt.getText();
                String name=bnameTxt.getText();
                String author=bauthTxt.getText();
                Category category=catBox.getValue();
                double price=Double.parseDouble(bpriceTxt.getText());

                Book<String> book=new Book<>(bid,name,author,category,price);
                books.add(book);
            } catch (Exception e1) {
                System.out.println(e1);
            }
        });

        Label subtitle2=new Label("\nView All Books");

        Button viewAllBtn=new Button("View All Books");
        TextArea op1=new TextArea();

        viewAllBtn.setOnAction(e->{
            String output="";
            for(Book b:books){
                output+="Id: "+b.id+",Name: "+b.name+",Author: "+b.author+",Category: "+b.category+",Price: "+b.price+"\n";
            }
            if(books.size()==0){
                op1.setText("No books Found");
            }
            else{
                op1.setText(output);
            }
        });

        VBox layout1=new VBox();
        layout1.getChildren().addAll(subtitle1,bidTxt,bnameTxt,bauthTxt,catBox,bpriceTxt,addBtn,subtitle2,viewAllBtn,op1);
//---------------------------------------------------------------------------------------------

        Label subtitle3=new Label("Register User");

        TextField uidTxt=new TextField();
        uidTxt.setPromptText("Enter user id");

        TextField unameTxt=new TextField();
        unameTxt.setPromptText("Enter user name");

        Button registerBtn=new Button("Register Button");

        registerBtn.setOnAction(e->{
            try {
                String id=uidTxt.getText();
                String name=unameTxt.getText();

                User<String> user=new User<>(id,name);
                users.add(user);
            } catch (Exception e1) {
            }
        });

        Label subtitle4=new Label("View All Users");

        Button viewAllUsersBtn=new Button("View All Users");

        TextArea op2=new TextArea();
        viewAllUsersBtn.setOnAction(e->{
            String output="";
            for(User u:users){
                output+="Id: "+u.id+",Name: "+u.name+"\n";
            }

            if(users.isEmpty()){
                op2.setText("No users found");
            }
            else{
                op2.setText(output);
            }
        });

        VBox layout2=new VBox();

        layout2.getChildren().addAll(subtitle3,uidTxt,unameTxt,registerBtn,subtitle4,viewAllUsersBtn,op2);

//----------------------------------------------------------------------------------
        Label subtitle5=new Label("Issue Book");

        TextField iUidTxt=new TextField();
        iUidTxt.setPromptText("Enter issuer id");

        TextField iBidTxt=new TextField();
        iBidTxt.setPromptText("Enter book id");

        DatePicker d1=new DatePicker();
        d1.setPromptText("Enter issue date");

        DatePicker d2=new DatePicker();
        d2.setPromptText("Enter return date");

        Button issueBtn=new Button("Issue Button");

        issueBtn.setOnAction(e->{
            try {
                String uid=iUidTxt.getText();
                String bid=iBidTxt.getText();
                LocalDate date1=d1.getValue();
                LocalDate date2=d2.getValue();

                User user=null;
                Book book=null;

                for(Book b:books){
                    if(b.id.equals(bid)){
                        book=b;
                        break;
                    }
                }
                for(User u:users){
                    if(u.id.equals(uid)){
                        user=u;
                        break;
                    }
                }
                if(user==null){
                    throw new CustomException("User not found");
                }
                if(book==null){
                    throw new CustomException("Book not found");
                }

                Period p=Period.between(date1, date2);
                int days=p.getDays();
                double fine=2*days;

                Issued issue=new Issued(user, book, days, fine);
                takes.add(issue);
            } catch (Exception e1) {
                System.out.println(e1);
            }
        });
        Label subtitle6=new Label("View All Book Issues");
        Button viewAllIssueBtn=new Button("View All Issues");
        TextArea op3=new TextArea();
        viewAllIssueBtn.setOnAction(e->{
            String output="";
            for(Issued t:takes){
                output+="User Id: "+t.user.id+"User Name: "+t.user.name+" Book Id: "+t.book.id+"Author: "+t.book.author+" Days: "+t.days+" Fine: "+t.fine+"\n";
            }
            if(takes.isEmpty()){
                op3.setText("No issues found");
            }
            else{
                op3.setText(output);
            }
        });

        VBox layout3=new VBox();
        layout3.getChildren().addAll(subtitle5,iUidTxt,iBidTxt,d1,d2,issueBtn,subtitle6,viewAllIssueBtn,op3);

        TabPane tabpane=new TabPane();
        tabpane.getTabs().addAll(
            new Tab("Book Management",layout1),
            new Tab("User Management",layout2),
            new Tab("Issue",layout3)
        );
        Scene scene=new Scene(tabpane,400,400);
        stage.setTitle("Library Management");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) throws Exception {
        launch();
    }
}
