package model;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;

public class BankAccount {
    private String accountId;
    private double balance;

    public BankAccount() {}

    public BankAccount(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Lỗi: Số tiền gửi phải lớn hơn 0!");
        }
        balance += amount;
        System.out.printf("  -> Gửi thành công %,.0f VNĐ vào tài khoản %s.\n", amount, accountId);
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Lỗi: Số tiền rút phải lớn hơn 0!");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Lỗi: Số dư không đủ để rút!");
        }
        balance -= amount;
        System.out.printf("  -> Rút thành công %,.0f VNĐ từ tài khoản %s.\n", amount, accountId);
    }

    @Override
    public String toString() {
        return String.format("[STK: %-10s | Số dư: %,.0f VNĐ]", accountId, balance);
    }
}