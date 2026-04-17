import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;

public class SequenceGenerator {

    public String getCurrentValue(String sequenceName) throws SQLException {

        String name = sequenceName.toUpperCase();
        String prefix = name;

        try (Connection connection = DataSourceFactory.getConnection()) {

            try (PreparedStatement selectStatement = connection.prepareStatement(
                    "SELECT value FROM sequences WHERE name = ?")) {

                selectStatement.setString(1, name);
                long currentValue;
                try (ResultSet rs = selectStatement.executeQuery()) {

                    if (rs.next()) {
                        currentValue = rs.getLong("value");
                        return prefix + '-' + new DecimalFormat("0000").format(currentValue); // Return this format - USER-0001
                    } else {
                        return "No Sequence Found!";
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to get sequence for: " + name, e);
        }
    }


    public String getNextValue(String sequenceName) throws SQLException {

        String name = sequenceName.toUpperCase();
        String prefix = name;

        try (Connection connection = DataSourceFactory.getConnection()) {

            connection.setAutoCommit(false);
            long nextValue;

            try (PreparedStatement selectStatement = connection.prepareStatement(
                    "SELECT value FROM sequences WHERE name = ? FOR UPDATE")) {

                selectStatement.setString(1, name);

                try (ResultSet rs = selectStatement.executeQuery()) {

                    if (rs.next()) {
                        long currentValue = rs.getLong("value");
                        nextValue = currentValue + 1;

                        // update existing sequence
                        try (PreparedStatement updateStatement = connection.prepareStatement(
                                "UPDATE sequences SET value = ? WHERE name = ?")) {

                            updateStatement.setLong(1, nextValue);
                            updateStatement.setString(2, name);
                            updateStatement.executeUpdate();
                        }

                    } else {
                        nextValue = 1;

                        // insert new sequence
                        try (PreparedStatement insertStatement = connection.prepareStatement(
                                "INSERT INTO sequences (name, value) VALUES (?, ?)")) {

                            insertStatement.setString(1, name);
                            insertStatement.setLong(2, nextValue);
                            insertStatement.executeUpdate();
                        }
                    }
                }
            }

            connection.commit();
            return prefix + '-' + new DecimalFormat("0000").format(nextValue); // Return this format - USER-0001

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate sequence for: " + name, e);
        }
    }
}