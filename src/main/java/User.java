import java.sql.SQLException;

public class User {

    private String userID;

    public User() throws SQLException {
        this.userID = new SequenceGenerator().getNextValue("user");
    }

    @Override
    public String toString() {
        return "New user created with id "+ userID;
    }
}
