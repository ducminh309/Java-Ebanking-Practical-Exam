package org.fai.ebanking;

public class AccountBank {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public AccountBank() {
        this.accountNumber = "";
        this.accountHolderName = "";
        this.balance = 0.0;
    }

    public AccountBank(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0.0;
            System.out.println("⚠️ Balance không thể âm. Đặt về 0.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("⚠️ Balance không thể âm!");
        }
    }

    public void displayAccountInfo() {
        System.out.println("===== Account Information =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("===============================");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Nạp thành công " + amount + " vào tài khoản.");
        } else {
            System.out.println("⚠️ Số tiền nạp phải lớn hơn 0.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("✅ Rút thành công " + amount + " từ tài khoản.");
            } else {
                System.out.println("⚠️ Số dư không đủ để rút.");
            }
        } else {
            System.out.println("⚠️ Số tiền rút phải lớn hơn 0.");
        }
    }

    public void transfer(AccountBank destination, double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                destination.deposit(amount);
                System.out.println("✅ Chuyển thành công " + amount + " đến tài khoản " + destination.getAccountNumber());
            } else {
                System.out.println("⚠️ Số dư không đủ để chuyển.");
            }
        } else {
            System.out.println("⚠️ Số tiền chuyển phải lớn hơn 0.");
        }
    }
}
