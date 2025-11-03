import java.util.Date;

public class Cuenta {

    private int id = 0;
    private double balance = 0;
    private double annualInterestRate = 0;
    private Date dateCreated = new Date();

public Cuenta(){}

public Cuenta(int id, double balance){
    balance = this.balance;
    id = this.id;
}

public int getId(){
    return id;
}

public void setId(int id){
    this.id = id;
}

public double getBalance(){
    return balance;
}

public void setBalance(double balance){
    this.balance = balance;
}

public double getAnnualInterestRate(){
    return annualInterestRate;
}

public void setAnnualInterestRate(double annualInterestRate){
    this.annualInterestRate = annualInterestRate;
}

public Date getDateCreatead(){
    return dateCreated;
}

public double getMonthlyInterestRate(){
    return (getAnnualInterestRate()/12)/100; 
}

public double getMonthlyInterest(){
    return getMonthlyInterestRate()*getBalance();
}

public void withdraw(double input){
    setBalance(getBalance() - input);
}

public void deposit(double input){
    setBalance(getBalance() + input);
}

}
