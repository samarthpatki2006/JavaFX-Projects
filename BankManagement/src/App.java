import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

enum ACCOUNT_TYPE {SAVINGS,CURRENT,FIXED};
enum TRANSACTION_TYPE {WITHDRAW,DEPOSIT,TRANSFER};
class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException() {
        super("Insufficient balance");
    }  
}
class AccountAlreadyExistsException extends Exception{
    public AccountAlreadyExistsException() {
        super("Account with the same account no alread exists");
    }  
}
class AccountNotFoundException extends Exception{
    public AccountNotFoundException() {
        super("Account with the given account no does not exist");
    }  
}
class Account{
    int accNo;
    String name;
    double balance;
    ACCOUNT_TYPE type;
    public Account(int accNo,String name,ACCOUNT_TYPE type) {
        this.accNo=accNo;
        this.name=name;
        this.balance=0;
        this.type=type;
        this.logAccount();
    }

    public void deposit(double amt){
        this.balance+=amt;
        this.logTransaction(TRANSACTION_TYPE.DEPOSIT,amt);
    }
    public void withdraw(double amt) throws InsufficientBalanceException{
        if(this.balance<=amt){
            throw new InsufficientBalanceException();
        }
        this.balance-=amt;
        this.logTransaction(TRANSACTION_TYPE.WITHDRAW,amt);
    }
    public void transferAmount(Account a,double amt) throws InsufficientBalanceException{
        if(this.balance<=amt){
            throw new InsufficientBalanceException();
        }
        this.balance-=amt;
        a.balance+=amt;
        this.logTransaction(TRANSACTION_TYPE.TRANSFER,amt);
    }
    public void logAccount(){
        try (FileWriter fw=new FileWriter("Accounts.txt",true)){
            String data=this.accNo+","+this.name+","+this.type+","+this.balance+"\n";
            fw.write(data);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void logTransaction(TRANSACTION_TYPE transType,double amt){
        try (FileWriter fw=new FileWriter("Transactions.txt",true)){
            String data=this.accNo+","+transType+","+amt+"\n";
            fw.write(data);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public static String getAllTransactions(){
        String data="";
        String line;
        try (BufferedReader br=new BufferedReader(new FileReader("Transactions.txt"))){
            while((line=br.readLine())!=null){
                data+=line+"\n";
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return data;
    }
}
public class App extends Application{
    ArrayList<Account> accounts=new ArrayList<>();
    @Override
    public void start(Stage stage){

        Label subtitle1=new Label("\nCreate An Account");

        TextField accNoTxt=new TextField();
        accNoTxt.setPromptText("Enter account no");

        TextField nameTxt=new TextField();
        nameTxt.setPromptText("Enter account holder name");

        ComboBox<ACCOUNT_TYPE> accTypeBox=new ComboBox<>();
        accTypeBox.setValue(ACCOUNT_TYPE.SAVINGS);
        accTypeBox.getItems().addAll(ACCOUNT_TYPE.values());

        Button createBtn=new Button("Create Account");
        Label createStatus=new Label();
        createBtn.setOnAction(e->{
            int accNo=Integer.parseInt(accNoTxt.getText());
            String name=nameTxt.getText();
            ACCOUNT_TYPE type=accTypeBox.getValue();
            try {
                for(Account a:accounts){
                    if(a.accNo==accNo){
                        throw new AccountAlreadyExistsException();
                    }
                }
                Account account=new Account(accNo,name,type);
                accounts.add(account);
                createStatus.setText("Account Created Successfully");
            } catch (Exception e1) {
                createStatus.setText("Account creation failed: "+e1.getMessage());
            }
            accNoTxt.setText("");
            nameTxt.setText("");
        });

        Label subtitle2=new Label("\nView All Accounts\n");
        Button viewAllAccBtn=new Button("View All Accounnts");
        Label viewAllStatus=new Label();
        TextArea op1=new TextArea();

        viewAllAccBtn.setOnAction(e->{
            String output="";
            for(Account a:accounts){
                output+="Account No: "+a.accNo+" Name: "+a.name+" Balance: "+a.balance+" Account Type: "+a.type+"\n";
            }
            if(accounts.size()==0){
                op1.setText("No accounts found");
            }
            else{
                op1.setText(output);
            }
            viewAllStatus.setText("All Account Details Fetched.");
        });

        Label subtitle7=new Label("\nSearch Account Using Account No Or Type: ");
        TextField searchAccNo=new TextField();
        searchAccNo.setPromptText("Enter Account no");

        ComboBox<ACCOUNT_TYPE> searchType=new ComboBox<>();
        searchType.setPromptText("Choose Account Type");
        searchType.getItems().addAll(ACCOUNT_TYPE.values());

        Label warning=new Label("By default search only using account no.");
        
        Button searchBtn=new Button("Search");
        Label searchStatus=new Label();
        TextArea op4=new TextArea();
        searchBtn.setOnAction(e->{
            ACCOUNT_TYPE type=searchType.getValue();
            System.out.println(type);
            int accNo=Integer.parseInt(searchAccNo.getText());
            int flag=0;
            Account displayAccount=null;
            try {
                for(Account a:accounts){
                    if(a.accNo==accNo && type==null || a.accNo==accNo && type.compareTo(a.type)==0){
                        displayAccount=a;
                        flag=1;
                        break;
                    }
                }
                if(flag==0){
                    op4.setText("No Records Found");
                    throw new AccountNotFoundException();
                }
                else{
                    op4.setText("Account No: " +displayAccount.accNo+",Name: "+displayAccount.name+",Balance: "+displayAccount.balance+",Type: "+displayAccount.type);
                }
            } catch (Exception e1) {
                System.out.println(e1);
                searchStatus.setText(e1.getMessage());
            }
        });

        VBox layout1=new VBox();
        layout1.getChildren().addAll(subtitle1,accNoTxt,nameTxt,accTypeBox,createBtn,createStatus,subtitle2,viewAllAccBtn,viewAllStatus,op1,subtitle7,searchAccNo,searchType,warning,searchBtn,searchStatus,op4);
        ScrollPane scrollPane1=new ScrollPane();
        scrollPane1.setContent(layout1);


//-------------------------------------------------------------------------------------------------------------------------

        Label subtitle3=new Label("Deposit Amount");
        TextField dpAccNo=new TextField();
        dpAccNo.setPromptText("Enter account no");
        TextField dpAmount=new TextField();
        dpAmount.setPromptText("Enter amount");

        Button depBtn=new Button("Deposit");

        Label depositStatus=new Label();

        depBtn.setOnAction(e->{
            int accNo=Integer.parseInt(dpAccNo.getText());
            double amt=Double.parseDouble(dpAmount.getText());
            dpAccNo.setText("");
            dpAmount.setText("");
            int flag=0;

            try {
                for(Account a:accounts){
                    if(a.accNo==accNo){
                        flag=1;
                        a.deposit(amt);
                        break;
                    }
                }
                if(flag==0){
                    throw new AccountNotFoundException();
                }
                else{
                    depositStatus.setText("Deposit Successfull");
                }
            } 
            catch (Exception e1) {
                System.out.println(e1);
                depositStatus.setText("Deposit Failed: "+e1.getMessage());
            }
        });



        Label subtitle4=new Label("Withdraw Amount");
        TextField wAccNo=new TextField();
        wAccNo.setPromptText("Enter account no");
        TextField wAmount=new TextField();
        wAmount.setPromptText("Enter amount");

        Button wBtn=new Button("Withdraw");

        Label wStatus=new Label();

        wBtn.setOnAction(e->{
            int accNo=Integer.parseInt(wAccNo.getText());
            double amt=Double.parseDouble(wAmount.getText());
            wAccNo.setText("");
            wAmount.setText("");

            int flag=0;

            try {
                for(Account a:accounts){
                    if(a.accNo==accNo){
                        flag=1;
                        a.withdraw(amt);
                        break;
                    }
                }
                if(flag==0){
                    throw new AccountNotFoundException();
                }
                else{
                    wStatus.setText("Withdraw Successfull");
                }
            } 
            catch (Exception e1) {
                System.out.println(e1);
                wStatus.setText("Withdraw Failed: "+e1.getMessage());
            }
        });

        Label subtitle5=new Label("Transfer Amount");
        TextField sAccNoTxt=new TextField();
        sAccNoTxt.setPromptText("Enter sender account no");

        TextField rAccNoTxt=new TextField();
        rAccNoTxt.setPromptText("Enter receiver account no");

        TextField transferAmtTxt=new TextField();
        transferAmtTxt.setPromptText("Enter amount to bo transfered");

        Button transferBtn=new Button("Transfer Amount");

        Label transferStatus=new Label();

        transferBtn.setOnAction(e->{
            int sAccNo=Integer.parseInt(sAccNoTxt.getText());
            int rAccNo=Integer.parseInt(rAccNoTxt.getText());
            double transferAmount=Double.parseDouble(transferAmtTxt.getText());

            sAccNoTxt.setText("");
            rAccNoTxt.setText("");
            transferAmtTxt.setText("");

            int flag=0;
            Account sAccount=null;
            Account rAccount=null;
            try {
                for(Account a:accounts){
                    if(a.accNo==sAccNo){
                        flag=1;
                        sAccount=a;
                        break;
                    }
                }
                if(flag==0){
                    throw new AccountNotFoundException();
                }
                flag=0;
                for(Account a:accounts){
                    if(a.accNo==rAccNo){
                        flag=1;
                        rAccount=a;
                        break;
                    }
                }
                if(flag==0){
                    throw new AccountNotFoundException();
                }
                sAccount.transferAmount(rAccount,transferAmount);
                transferStatus.setText("Transfer Successfull.");
            } catch (Exception e1) {
                System.out.println(e1);
                transferStatus.setText("Transfer Failed: "+e1.getMessage());
            }
        });

        Label subtitle6=new Label("\nView All Transaction logs");
        Button viewAllTransBtn=new Button("View Transactions");
        TextArea op3=new TextArea();

        viewAllTransBtn.setOnAction(e->{
            String data=Account.getAllTransactions();
            if(data.equals("")){
                op3.setText("No Transactions Found");
            }
            else{
                op3.setText(data);
            }
        });
        VBox layout2=new VBox();
        layout2.getChildren().addAll(subtitle3,dpAccNo,dpAmount,depBtn,depositStatus,subtitle4,wAccNo,wAmount,wBtn,wStatus,subtitle5,sAccNoTxt,rAccNoTxt,transferAmtTxt,transferBtn,transferStatus,subtitle6,viewAllTransBtn,op3);
        ScrollPane scrollPane2=new ScrollPane();
        scrollPane2.setContent(layout2);
// ------------------------------------------------------------------------------------------------------------------------
        TabPane tabPane=new TabPane();
        tabPane.getTabs().addAll(
            new Tab("Account Management",scrollPane1),
            new Tab("Amount Transfers",scrollPane2)
        );

        Scene scene=new Scene(tabPane,500,500);
        stage.setTitle("Bank Management");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) throws Exception {
        launch();
    }
}
