package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    
    private static final Logger logger = LoggerFactory.getLogger(UserDaoJDBCImpl.class);

    private static final String CREATE_USERS_TABLE = """
                CREATE TABLE users (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    name VARCHAR(50) CHECK (LENGTH(name) >= 2) NOT NULL,
                    lastname VARCHAR(50) CHECK (LENGTH(lastname) >= 2) NOT NULL,
                    age TINYINT CHECK (age > 0)
                );
                """;
    private static final String DROP_USERS_TABLE = "DROP TABLE users";
    private static final String INSERT_INTO_USERS = "INSERT INTO users (name, lastname, age) VALUES (?, ?, ?)";
    private static final String DELETE_FROM_USERS_BY_ID = "DELETE FROM users WHERE id = ?";
    private static final String SELECT_FROM_USERS = "SELECT * FROM users";
    private static final String TRUNCATE_USERS_TABLE = "TRUNCATE TABLE users";
    
    public void createUsersTable() {
        try (
            Connection conn = Util.GetUserdbConnection();
            Statement statement = conn.createStatement();
        ) {
            statement.execute(CREATE_USERS_TABLE);
            logger.info("users table created");
        } catch (SQLException e) {
            logger.error(
                "create users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
    }

    public void dropUsersTable() {
        try (
            Connection conn = Util.GetUserdbConnection();
            Statement statement = conn.createStatement();
        ) {
            statement.execute(DROP_USERS_TABLE);
            logger.info("users table deleted");
        } catch (SQLException e) {
            logger.error(
                "drop users table error: SQLState={}, message={}",
                e.getSQLState(), e.getMessage(),
                e);
        }
    }

    public void saveUser(String name, String lastName, byte age) {
        try (
            Connection conn = Util.GetUserdbConnection();
            PreparedStatement stmt = conn.prepareStatement(INSERT_INTO_USERS)
        ) {
            stmt.setString(1, name);
            stmt.setString(2, lastName);
            stmt.setByte(3, age);
            stmt.executeUpdate();
            logger.info("User with name - {} added to database", name);
        } catch (SQLException e) {
            logger.error(
                "save user into users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
    }

    public void removeUserById(long id) {
        if (id < 1) {
            logger.error("id must be greater than or equal to 1");
            return;
        }
        
        try (
            Connection conn = Util.GetUserdbConnection();
            PreparedStatement stmt = conn.prepareStatement(DELETE_FROM_USERS_BY_ID)
        ) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            logger.error(
                "remove user with id={} error : SQLState={}, message={}",
                id, e.getSQLState(),
                e.getMessage(),
                e);
        }
    }

    public List<User> getAllUsers() {
        try (
            Connection conn = Util.GetUserdbConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(SELECT_FROM_USERS);
        ) {
            List<User> result = new ArrayList<>();
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setName(rs.getString("name"));
                user.setLastName(rs.getString("lastname"));
                user.setAge(rs.getByte("age"));
                result.add(user);
            }
            
            return result;
            
        } catch (SQLException e) {
            logger.error(
                "get all users from users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
        
        return Collections.EMPTY_LIST;
    }

    public void cleanUsersTable() {
        try (
            Connection conn = Util.GetUserdbConnection();
            Statement stmt = conn.createStatement();
        ) {
            stmt.executeUpdate(TRUNCATE_USERS_TABLE);
            logger.info("users table cleared");
        } catch (SQLException e) {
            logger.error(
                "clean users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
    }
}
