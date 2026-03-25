public class Account {

    public String tittle, accno, branch,bank;
    private double balance;
    
    public Account(){

    }

    public void openAccount(String t, String a, String b, String bn, double bal){
        this.tittle = t;
        this.accno = a;
        this.branch = b;
        this.bank = bn;
        this.balance = bal;
    }

    public void Withdraw( double amt){
        balance = balance - amt;
    }

    public void Deposit (double amt){
        balance = balance + amt;
    }

    public static void main(String[]args){
Account acc1 = new Account();
acc1.openAccount("Mustafa","42201","Karachi","Meezan Bank",100000);
System.out.println("Account Holder Name:"+acc1.tittle);
System.out.println("Account Balance:"+acc1.balance);

acc1.Deposit(2000);
System.out.println("Account Balance After Deposit:"+acc1.balance);

    }
}
