import java.sql.*;
import java.util.Scanner;

public class BankOperations {

    Connection connection;
    Scanner scanner;

    public BankOperations(Connection connection, Scanner scanner) {

        this.connection = connection;
        this.scanner = scanner;
    }

    // CREATE ACCOUNT
    public void createAccount() throws SQLException {

        String query = "insert into users(acc_no,user_name,user_password,balance) values(?,?,?,?)";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        while (true) {

            System.out.print("Enter your user_name: ");
            String user_name = scanner.nextLine();

            System.out.print("Enter your user_password: ");
            String user_password = scanner.nextLine();

            System.out.print("Enter your account number: ");
            int acc_no = scanner.nextInt();

            System.out.print("Enter your initial balance: ");
            double balance = scanner.nextDouble();

            preparedStatement.setInt(1, acc_no);
            preparedStatement.setString(2, user_name);
            preparedStatement.setString(3, user_password);
            preparedStatement.setDouble(4, balance);

            int rowAffected = preparedStatement.executeUpdate();

            if (rowAffected > 0) {

                System.out.println("Account created successfully..!!");

            } else {

                System.out.println("Account not created..!!");
            }

            System.out.print("Want to create more accounts(Y/N): ");

            char ch = scanner.next().charAt(0);
            scanner.nextLine();

            if (ch == 'y' || ch == 'Y') {
                continue;
            } else {
                break;
            }
        }
    }

    // DISPLAY ACCOUNTS
    public void displayAccounts() throws SQLException {

        String query = "select * from users";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        ResultSet resultSet = preparedStatement.executeQuery();

        System.out.println("Showing all the accounts..!!");

        System.out.println("----------");

        while (resultSet.next()) {

            System.out.println("Account no: " + resultSet.getInt("acc_no"));

            System.out.println("User_Name: " + resultSet.getString("user_name"));

            System.out.println("Balance: " + resultSet.getDouble("balance"));

            System.out.println("----------");
        }
    }

    // DEPOSIT MONEY
    public void depositMoney() throws SQLException {

        System.out.print("Enter your account number: ");
        int acc_no = scanner.nextInt();

        String query = "select * from users where acc_no = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1, acc_no);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {

            System.out.print("Enter the amount you want to deposit: ");

            double amt = scanner.nextDouble();

            if (amt > 0) {

                String depositQuery =
                        "update users set balance = balance + ? where acc_no = ?";

                PreparedStatement preparedStatement1 = connection.prepareStatement(depositQuery);

                preparedStatement1.setDouble(1, amt);
                preparedStatement1.setInt(2, acc_no);

                int rowAffected = preparedStatement1.executeUpdate();

                if (rowAffected > 0) {

                    System.out.println("Money deposited successfully..!!");
                }

            } else {

                System.out.println("Enter a valid deposit amount..!!");
            }

        } else {

            System.out.println("Account does not exist..!!");
        }
    }

    // WITHDRAW MONEY
    public void withdrawMoney() throws SQLException {

        System.out.print("Enter your account number: ");
        int acc_no = scanner.nextInt();

        String query = "select * from users where acc_no = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1, acc_no);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {

            double currentBalance = resultSet.getDouble("balance");

            System.out.print("Enter the amount you want to withdraw: ");

            double amt = scanner.nextDouble();

            if (amt <= 0) {

                System.out.println("Enter a valid withdrawal amount..!!");
            }

            else if (currentBalance == 0) {

                System.out.println("Your current balance is 0..!!");
            }

            else if (amt <= currentBalance) {

                String withdrawQuery = "update users set balance = balance - ? where acc_no = ?";

                PreparedStatement preparedStatement1 = connection.prepareStatement(withdrawQuery);

                preparedStatement1.setDouble(1, amt);
                preparedStatement1.setInt(2, acc_no);

                int rowAffected = preparedStatement1.executeUpdate();

                if (rowAffected > 0) {

                    System.out.println("Money withdrawn successfully..!!");
                }

            } else {

                System.out.println("Insufficient balance..!!");
            }

        } else {

            System.out.println("Account does not exist..!!");
        }
    }

    // UPDATE ACCOUNT
    public void updateAccount() throws SQLException {

        System.out.print("Enter your account number: ");
        int acc_no = scanner.nextInt();
        scanner.nextLine();

        String query = "select * from users where acc_no = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1, acc_no);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {

            System.out.println("What would you like to update?");

            System.out.println("1: User_Name");
            System.out.println("2: User_Password");

            System.out.print("Enter your choice(1,2): ");

            int ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {

                case 1:

                    System.out.print("Enter your new user_name: ");

                    String username = scanner.nextLine();

                    String updateQuery = "update users set user_name = ? where acc_no = ?";

                    PreparedStatement preparedStatement1 = connection.prepareStatement(updateQuery);

                    preparedStatement1.setString(1, username);

                    preparedStatement1.setInt(2, acc_no);

                    int rowAffected = preparedStatement1.executeUpdate();

                    if (rowAffected > 0) {

                        System.out.println("user_name changed successfully..!!");
                    }

                    break;

                case 2:

                    System.out.print("Enter your new user_password: ");

                    String userpass = scanner.nextLine();

                    updateQuery = "update users set user_password = ? where acc_no = ?";

                    PreparedStatement preparedStatement2 = connection.prepareStatement(updateQuery);

                    preparedStatement2.setString(1, userpass);

                    preparedStatement2.setInt(2, acc_no);

                    rowAffected = preparedStatement2.executeUpdate();

                    if (rowAffected > 0) {

                        System.out.println("user_password changed successfully..!!");
                    }

                    break;

                default:

                    System.out.println("Invalid Choice..!!");
            }

        } else {

            System.out.println("Account does not exist..!!");
        }
    }

    // DELETE ACCOUNT
    public void deleteAccount() throws SQLException {

        System.out.print("Enter your account number: ");
        int acc_no = scanner.nextInt();

        String query = "delete from users where acc_no = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1, acc_no);

        int rowsAffected = preparedStatement.executeUpdate();

        if (rowsAffected > 0) {

            System.out.println("Account deleted successfully..!!");

        } else {

            System.out.println("Account does not exist..!!");
        }
    }
}