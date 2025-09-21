import java.util.Scanner;

class Account {
    private static int seq=1000;
    private static final String BANK="State Bank of India";
    private final int accountNumber;
    private String holder,email,phone;
    private double balance;

    public Account(String name,double initial,String mail,String ph){
        accountNumber=++seq; holder=name; balance=initial; email=mail; phone=ph;
        System.out.println("Account created successfully with Account Number: "+accountNumber);
    }
    public int getAccountNumber(){ return accountNumber; }

    public void deposit(double amt){
        if(amt>0){ balance+=amt; System.out.println("Deposit successful. New Balance: "+balance); }
        else System.out.println("Invalid deposit amount.");
    }
    public void withdraw(double amt){
        if(amt>0 && amt<=balance){ balance-=amt; System.out.println("Withdrawal successful. Remaining Balance: "+balance); }
        else System.out.println("Invalid amount or insufficient balance.");
    }
    public void displayAccountDetails(){
        System.out.println("===== Account Details =====");
        System.out.println("Bank: "+BANK);
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Holder Name: "+holder);
        System.out.println("Balance: "+balance);
        System.out.println("Email: "+email);
        System.out.println("Phone: "+phone);
    }
    public void updateContactDetails(String mail,String ph){
        email=mail; phone=ph; System.out.println("Contact details updated.");
    }
}

public class UserInterface {
    private final Scanner in=new Scanner(System.in);
    private final Account[] accs=new Account[50];
    private int size=0;

    private String readNonEmpty(String p){
        String s; do{ System.out.print(p); s=in.nextLine().trim(); }while(s.isEmpty()); return s;
    }
    private boolean isDigits(String s){ return s.matches("\\d+"); }
    private boolean isNum(String s){ return s.matches("\\d+(\\.\\d+)?"); }
    private int readAccNo(String p){
        String s; do{ s=readNonEmpty(p); }while(!isDigits(s)); return Integer.parseInt(s);
    }
    private double readAmt(String p){
        String s; do{ s=readNonEmpty(p); }while(!isNum(s) || Double.parseDouble(s)<=0); return Double.parseDouble(s);
    }
    private Account find(int no){
        for(int i=0;i<size;i++) if(accs[i].getAccountNumber()==no) return accs[i]; return null;
    }

    public void createAccount(){
        if(size>=accs.length){ System.out.println("Bank capacity reached."); return; }
        String name=readNonEmpty("Enter account holder name: ");
        double amt=readAmt("Enter initial deposit amount: ");
        String mail=readNonEmpty("Enter email address: ");
        String ph=readNonEmpty("Enter phone number: ");
        accs[size++]=new Account(name,amt,mail,ph);
    }
    public void performDeposit(){
        Account a=find(readAccNo("Enter account number: "));
        if(a!=null) a.deposit(readAmt("Enter deposit amount: ")); else System.out.println("Account not found.");
    }
    public void performWithdrawal(){
        Account a=find(readAccNo("Enter account number: "));
        if(a!=null) a.withdraw(readAmt("Enter withdrawal amount: ")); else System.out.println("Account not found.");
    }
    public void showAccountDetails(){
        Account a=find(readAccNo("Enter account number: "));
        if(a!=null) a.displayAccountDetails(); else System.out.println("Account not found.");
    }
    public void updateContact(){
        Account a=find(readAccNo("Enter account number: "));
        if(a!=null){ String mail=readNonEmpty("Enter new email: "); String ph=readNonEmpty("Enter new phone number: "); a.updateContactDetails(mail,ph); }
        else System.out.println("Account not found.");
    }

    public void mainMenu(){
        String c;
        do{
            System.out.println("\n===== Banking Application Menu =====");
            System.out.println("1. Create a new account\n2. Deposit money\n3. Withdraw money\n4. View account details\n5. Update contact details\n6. Exit");
            c=readNonEmpty("Enter your choice: ");
            if("1".equals(c)) createAccount();
            else if("2".equals(c)) performDeposit();
            else if("3".equals(c)) performWithdrawal();
            else if("4".equals(c)) showAccountDetails();
            else if("5".equals(c)) updateContact();
            else if(!"6".equals(c)) System.out.println("Invalid choice.");
        }while(!"6".equals(c));
        System.out.println("Exiting... Thank you!");
    }

    public static void main(String[] args){ new UserInterface().mainMenu(); }
}