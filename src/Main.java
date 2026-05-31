import exception.AccountNotFoundException;
import exception.InvalidAmountException;
import model.BankAccount;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        accounts.add(new BankAccount("001", 5000000)); // STK: 001 có 5 triệu
        accounts.add(new BankAccount("002", 2000000)); // STK: 002 có 2 triệu
        accounts.add(new BankAccount("003", 1000000)); // STK: 003 có 1 triệu

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n============= HỆ THỐNG NGÂN HÀNG =============");
            System.out.println("1. Xem danh sách tài khoản");
            System.out.println("2. Gửi tiền (Deposit)");
            System.out.println("3. Rút tiền (Withdraw)");
            System.out.println("4. Chuyển khoản (Transfer)");
            System.out.println("0. Thoát");
            System.out.println("==============================================");
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    displayAccounts();
                    break;
                case "2":
                    handleDeposit(scanner);
                    break;
                case "3":
                    handleWithdraw(scanner);
                    break;
                case "4":
                    handleTransfer(scanner);
                    break;
                case "0":
                    System.out.println("Cảm ơn quý khách đã sử dụng dịch vụ!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
        scanner.close();
    }

    private static void displayAccounts() {
        System.out.println("\n--- DANH SÁCH TÀI KHOẢN ---");
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    private static void handleDeposit(Scanner scanner) {
        try {
            System.out.print("Nhập Số Tài Khoản muốn gửi tiền vào: ");
            String accId = scanner.nextLine().trim();
            BankAccount acc = findAccountById(accId);

            if (acc == null) throw new AccountNotFoundException("Lỗi: Không tìm thấy tài khoản " + accId);

            System.out.print("Nhập số tiền cần gửi: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            acc.deposit(amount);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Số tiền nhập vào không hợp lệ (Phải là số)!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleWithdraw(Scanner scanner) {
        try {
            System.out.print("Nhập Số Tài Khoản muốn rút tiền: ");
            String accId = scanner.nextLine().trim();
            BankAccount acc = findAccountById(accId);

            if (acc == null) throw new AccountNotFoundException("Lỗi: Không tìm thấy tài khoản " + accId);

            System.out.print("Nhập số tiền cần rút: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            acc.withdraw(amount);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Số tiền nhập vào không hợp lệ (Phải là số)!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleTransfer(Scanner scanner) {
        try {
            System.out.print("Nhập Số Tài Khoản NGUỒN (Người chuyển): ");
            String sourceId = scanner.nextLine().trim();
            BankAccount sourceAcc = findAccountById(sourceId);

            if (sourceAcc == null) throw new AccountNotFoundException("Lỗi: Tài khoản nguồn không tồn tại!");

            System.out.print("Nhập Số Tài Khoản ĐÍCH (Người nhận): ");
            String targetId = scanner.nextLine().trim();
            BankAccount targetAcc = findAccountById(targetId);

            if (targetAcc == null) throw new AccountNotFoundException("Lỗi: Tài khoản đích không tồn tại!");

            if (sourceId.equals(targetId)) throw new InvalidAmountException("Lỗi: Không thể chuyển tiền cho chính mình!");

            System.out.print("Nhập số tiền cần chuyển: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            // Thực hiện giao dịch: Rút từ nguồn và Gửi vào đích
            System.out.println("\nĐang xử lý giao dịch...");
            sourceAcc.withdraw(amount); // Nếu lỗi thiếu tiền, nó sẽ bị ném (throw) và dừng tại đây
            targetAcc.deposit(amount);  // Chỉ được chạy khi lệnh rút ở trên thành công

            System.out.println("=> GIAO DỊCH CHUYỂN KHOẢN THÀNH CÔNG!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Số tiền nhập vào không hợp lệ (Phải là số)!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static BankAccount findAccountById(String accountId) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountId().equalsIgnoreCase(accountId)) {
                return acc;
            }
        }
        return null;
    }
}
