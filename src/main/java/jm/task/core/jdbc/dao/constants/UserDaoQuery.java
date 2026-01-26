package jm.task.core.jdbc.dao.constants;

public class UserDaoQuery {
    public static final String CREATE_USERS_TABLE = """
                CREATE TABLE users (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    name VARCHAR(50) CHECK (LENGTH(name) >= 2) NOT NULL,
                    lastname VARCHAR(50) CHECK (LENGTH(lastname) >= 2) NOT NULL,
                    age TINYINT CHECK (age > 0)
                );
                """;
    public static final String DROP_USERS_TABLE = "DROP TABLE users";
    public static final String TRUNCATE_USERS_TABLE = "TRUNCATE TABLE users";
    public static final String INSERT_INTO_USERS = "INSERT INTO users (name, lastname, age) VALUES (?, ?, ?)";
    public static final String DELETE_FROM_USERS_BY_ID = "DELETE FROM users WHERE id = ?";
    public static final String SELECT_FROM_USERS = "SELECT * FROM users";
}
