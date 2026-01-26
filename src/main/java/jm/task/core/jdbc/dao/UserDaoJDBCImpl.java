package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.dao.constants.UserDaoQuery;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(UserDaoJDBCImpl.class);
    
    public void createUsersTable() {
        try (
            Connection conn = Util.getUserdbConnection();
            Statement statement = conn.createStatement();
        ) {
            statement.execute(UserDaoQuery.CREATE_USERS_TABLE);
            LOGGER.info("users table created");
        } catch (SQLException e) {
            LOGGER.error(
                "create users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
    }

    public void dropUsersTable() {
        try (
            Connection conn = Util.getUserdbConnection();
            Statement statement = conn.createStatement();
        ) {
            statement.execute(UserDaoQuery.DROP_USERS_TABLE);
            LOGGER.info("users table deleted");
        } catch (SQLException e) {
            LOGGER.error(
                "drop users table error: SQLState={}, message={}",
                e.getSQLState(), e.getMessage(),
                e);
        }
    }

    public void saveUser(String name, String lastName, byte age) {
        try (
            Connection conn = Util.getUserdbConnection();
            PreparedStatement stmt = conn.prepareStatement(UserDaoQuery.INSERT_INTO_USERS)
        ) {
            stmt.setString(1, name);
            stmt.setString(2, lastName);
            stmt.setByte(3, age);
            stmt.executeUpdate();
            LOGGER.info("User with name - {} added to database", name);
        } catch (SQLException e) {
            LOGGER.error(
                "save user into users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
    }

    public void removeUserById(long id) {
        try (
            Connection conn = Util.getUserdbConnection();
            PreparedStatement stmt = conn.prepareStatement(UserDaoQuery.DELETE_FROM_USERS_BY_ID)
        ) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            LOGGER.error(
                "remove user with id={} error : SQLState={}, message={}",
                id, e.getSQLState(),
                e.getMessage(),
                e);
        }
    }

    public List<User> getAllUsers() {
        try (
            Connection conn = Util.getUserdbConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(UserDaoQuery.SELECT_FROM_USERS);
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
            LOGGER.error(
                "get all users from users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
        
        return Collections.EMPTY_LIST;
    }

    public void cleanUsersTable() {
        try (
            Connection conn = Util.getUserdbConnection();
            Statement stmt = conn.createStatement();
        ) {
            stmt.executeUpdate(UserDaoQuery.TRUNCATE_USERS_TABLE);
            LOGGER.info("users table cleared");
        } catch (SQLException e) {
            LOGGER.error(
                "clean users table error: SQLState={}, message={}",
                e.getSQLState(),
                e.getMessage(),
                e);
        }
    }
}
