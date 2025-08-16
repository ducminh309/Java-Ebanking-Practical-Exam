package org.fai.ebanking;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Tạo Tài Khoản 1 ===");
        System.out.print("Nhập số tài khoản: ");
        String accNum1 = scanner.nextLine();
        System.out.print("Nhập tên chủ tài khoản: ");
        String holder1 = scanner.nextLine();
        System.out.print("Nhập số dư ban đầu: ");
        double balance1 = scanner.nextDouble();
        scanner.nextLine();

        AccountBank account1 = new AccountBank(accNum1, holder1, balance1);

        System.out.println("\n=== Tạo Tài Khoản 2 ===");
        System.out.print("Nhập số tài khoản: ");
        String accNum2 = scanner.nextLine();
        System.out.print("Nhập tên chủ tài khoản: ");
        String holder2 = scanner.nextLine();
        System.out.print("Nhập số dư ban đầu: ");
        double balance2 = scanner.nextDouble();

        AccountBank account2 = new AccountBank(accNum2, holder2, balance2);

        System.out.println("\n--- Thông tin tài khoản ban đầu ---");
        account1.displayAccountInfo();
        account2.displayAccountInfo();


        System.out.println("\n=== Thực hiện giao dịch trên Account 1 ===");
        System.out.print("Nhập số tiền nạp: ");
        double depositAmount = scanner.nextDouble();
        account1.deposit(depositAmount);
        account1.displayAccountInfo();

        System.out.print("\nNhập số tiền rút: ");
        double withdrawAmount = scanner.nextDouble();
        account1.withdraw(withdrawAmount);
        account1.displayAccountInfo();

        System.out.print("\nNhập số tiền muốn chuyển từ Account 1 sang Account 2: ");
        double transferAmount = scanner.nextDouble();
        account1.transfer(account2, transferAmount);

        System.out.println("\n--- Thông tin tài khoản sau giao dịch ---");
        account1.displayAccountInfo();
        account2.displayAccountInfo();

        scanner.close();
    }
}