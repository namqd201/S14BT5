import java.util.ArrayList;
import java.util.List;

// ===== Custom Exception =====
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) {
        super(message);
    }
}

// ===== BankAccount class =====
class BankAccount {
    private String accountId;
    private double balance;

    // Constructor rong
    public BankAccount() {
    }

    // Constructor day du
    public BankAccount(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    // Getter & Setter
    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // ===== Nghiep vu =====

    // Gui tien
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("So tien gui khong hop le!");
        }
        balance += amount;
    }

    // Rut tien
    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException("So tien rut khong hop le!");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("So du khong du de rut!");
        }
        balance -= amount;
    }

    // Chuyen tien
    public void transfer(double amount, BankAccount target)
            throws InvalidAmountException, InsufficientBalanceException, AccountNotFoundException {

        if (target == null) {
            throw new AccountNotFoundException("Tai khoan dich khong ton tai!");
        }
        if (amount <= 0) {
            throw new InvalidAmountException("So tien chuyen khong hop le!");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("So du tai khoan nguon khong du!");
        }

        this.balance -= amount;
        target.balance += amount;
    }

    @Override
    public String toString() {
        return "Tai khoan: " + accountId + " | So du: " + balance;
    }
}

// ===== Main =====
public class ChuongTrinhNganHang {
    public static void main(String[] args) {

        List<BankAccount> accounts = new ArrayList<>();

        // Them tai khoan mau
        BankAccount acc1 = new BankAccount("A001", 1_000_000);
        BankAccount acc2 = new BankAccount("A002", 500_000);

        accounts.add(acc1);
        accounts.add(acc2);

        try {
            // Gui tien
            acc1.deposit(200_000);
            System.out.println("Gui tien thanh cong!");
            System.out.println(acc1);

            // Rut tien
            acc1.withdraw(300_000);
            System.out.println("Rut tien thanh cong!");
            System.out.println(acc1);

            // Chuyen tien
            acc1.transfer(400_000, acc2);
            System.out.println("Chuyen tien thanh cong!");
            System.out.println(acc1);
            System.out.println(acc2);

        } catch (InvalidAmountException
                 | InsufficientBalanceException
                 | AccountNotFoundException e) {

            System.out.println("Loi: " + e.getMessage());
        }
    }
}
