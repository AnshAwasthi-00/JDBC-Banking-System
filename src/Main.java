import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DBConnection.getConnection();

            Scanner scanner = new Scanner(System.in);

            BankOperations bank = new BankOperations(connection, scanner);

            System.out.println("Greetings, welcome to our Banking System..!!");

            while (true) {

                System.out.println("\nWhat would you like to do??");
                System.out.println("1: Create account");
                System.out.println("2: Display all accounts");
                System.out.println("3: Deposit money");
                System.out.println("4: Withdraw money");
                System.out.println("5: Update existing account");
                System.out.println("6: Delete existing account");
                System.out.println("7: Exit");

                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        bank.createAccount();
                        break;

                    case 2:
                        bank.displayAccounts();
                        break;

                    case 3:
                        bank.depositMoney();
                        break;

                    case 4:
                        bank.withdrawMoney();
                        break;

                    case 5:
                        bank.updateAccount();
                        break;

                    case 6:
                        bank.deleteAccount();
                        break;

                    case 7:
                        System.out.println("Exiting, thank you..!!");

                        connection.close();
                        scanner.close();

                        return;

                    default:
                        System.out.println("Enter a valid choice..!!");
                }

                System.out.print("Would you like to continue?(Y/N): ");

                char ch = scanner.next().charAt(0);
                scanner.nextLine();

                if (ch == 'n' || ch == 'N') {
                    break;
                }
            }

            connection.close();
            scanner.close();

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}