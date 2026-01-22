package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    
    private static final Logger logger = LoggerFactory.getLogger(UserDaoJDBCImpl.class);
    
    public UserDaoJDBCImpl() {
    
    }

    public void createUsersTable() {
        try (Connection connection = Util.GetConnection()) {
            Statement statement = connection.createStatement();
            statement.execute("CREATE DATABASE users");
        } catch (SQLException e) {
            logger.error(e.getMessage());
        }
    }

    public void dropUsersTable() {

    }

    public void saveUser(String name, String lastName, byte age) {

    }

    public void removeUserById(long id) {

    }

    public List<User> getAllUsers() {
        return null;
    }

    public void cleanUsersTable() {

    }
}
