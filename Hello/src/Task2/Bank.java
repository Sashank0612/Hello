package Task2;

class Bank {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount account = new BankAccount();

        account.setAccountNumber("1234567894");
        account.setBalance(1000.56);

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Initial Balance: " + account.getBalance());

        account.deposit(500);   // Valid deposit
        account.deposit(-200);  // Invalid deposit
        System.out.println("Final Balance: " + account.getBalance());
	}
}
class BankAccount {
	private String accountNumber;
    private double balance;

    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
        else {
            System.out.println("Deposit amount must be positive.");
        }
    } 
}


