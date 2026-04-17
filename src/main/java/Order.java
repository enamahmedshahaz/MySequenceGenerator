import java.sql.SQLException;

public class Order {

    private String orderID;

    public Order() throws SQLException {
        this.orderID = new SequenceGenerator().getNextValue("order");
    }



    @Override
    public String toString() {
        return "New order created with id "+ orderID;
    }


}
