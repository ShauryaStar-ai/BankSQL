package com.example.shaurya.BankingSystem.Service;

import com.example.shaurya.BankingSystem.Entities.Account;
import com.example.shaurya.BankingSystem.Entities.User;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Service
public class AccountService {
    private final DataSource dataSource;
    public AccountService(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    public boolean openAccount(Account account){
        // getting important info from account class
        String customerName = account.getCustomer_name();
        double balance = account.getBalance();
        int userid = account.getUserid();

        String sql = "INSERT INTO accounts (customer_name, balance, userid) VALUES (?,?,?)";

        // now we have to get connection
        try(Connection connection = dataSource.getConnection()){
            PreparedStatement statement = connection.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            statement.setString(1,customerName);
            statement.setDouble(2,balance);
            statement.setInt(3,userid);

            int affectedRows = statement.executeUpdate();
            if(affectedRows > 0){
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        account.setAccount_id(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            else{
                return false;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public Account seeLoginedUser(String username, String password){
        String sql = "SELECT userid FROM users WHERE username = ? AND password = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int userId = resultSet.getInt("userid");
                    String sql2nd = "SELECT * FROM accounts WHERE userid = ?";
                    try (PreparedStatement statement2 = connection.prepareStatement(sql2nd)) {
                        statement2.setInt(1, userId);
                        try (ResultSet resultSet2 = statement2.executeQuery()) {
                            if (resultSet2.next()) {
                                Account account = new Account();
                                account.setAccount_id(resultSet2.getInt("account_id"));
                                account.setCustomer_name(resultSet2.getString("customer_name"));
                                account.setBalance(resultSet2.getDouble("balance"));
                                account.setUserid(resultSet2.getInt("userid"));
                                return account;
                            }
                        }
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error while fetching user's account: " + e.getMessage(), e);
        }
        return null;
    }
    public Account findAccountById(int id){
        try(Connection connection = dataSource.getConnection()){
            Account account = new Account();
            String sql = "SELECT * FROM accounts WHERE account_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1,id);
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                account.setAccount_id(resultSet.getInt("account_id"));
                account.setCustomer_name(resultSet.getString("customer_name"));
                account.setBalance(resultSet.getDouble("balance"));
                account.setUserid(resultSet.getInt("userid"));
                return account;
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e);

        }
        return null;
    }
    public boolean addMoneyToAccount(int account_id,double amount){
        try(Connection connection = dataSource.getConnection()){
            String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setDouble(1,amount);
            statement.setInt(2,account_id);
            int affectedRows = statement.executeUpdate();
            if(affectedRows > 0){
                return true;
            }
            else{
                return false;
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean removeMoneyToAccount(int account_id,double amount){
        try(Connection connection = dataSource.getConnection()){
            String sql = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setDouble(1,amount);
            statement.setInt(2,account_id);
            int affectedRows = statement.executeUpdate();
            if(affectedRows > 0){
                return true;
            }
            else{
                return false;
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean transferMoney(int fromId, int toId, double amount) {
        Account fromAccount = findAccountById(fromId);
        Account toAccount = findAccountById(toId);
        if (fromAccount == null || toAccount == null) {
            return false;
        }
        if (fromAccount.getBalance() < amount) {
            return false;
        }
        try (Connection connection = dataSource.getConnection()) {
            connection.setAutoCommit(false);
            try {
                removeMoneyToAccount(fromId, amount);
                addMoneyToAccount(toId, amount);
                connection.commit();
                return true;
            }
            catch (Exception e) {
                connection.rollback();
                return false;
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }
            return false;

        }




}
