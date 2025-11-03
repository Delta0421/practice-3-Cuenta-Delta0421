import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {

        Cuenta Cuenta1 = new Cuenta();
        Cuenta1.setId(1122);
        Cuenta1.setBalance(20000);

        Cuenta1.setAnnualInterestRate(.045);
        
        Cuenta1.withdraw(2500);
        Cuenta1.deposit(3000);
        
        System.out.println("Saldo: " + Cuenta1.getBalance());
        System.out.println("Interes mensual: " + Cuenta1.getMonthlyInterest());
        System.out.println("Fecha de creacion: " + Cuenta1.getDateCreatead());
    }

    boolean running = true;
    Scanner inputScanner = new Scanner(System.in);
    int identificacion = 0;


}
