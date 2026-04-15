package app;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BillingController {

    @FXML
    private TextField customerName;

    @FXML
    private TextField productName;

    @FXML
    private TextField price;

    @FXML
    public void generateBill() {
        try {
            Connection con = DBConnection.connect();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO bills(customerName, productName, price) VALUES(?,?,?)"
            );

            ps.setString(1, customerName.getText());
            ps.setString(2, productName.getText());
            ps.setDouble(3, Double.parseDouble(price.getText()));

            ps.executeUpdate();

            PDFGenerator.generate(
                    customerName.getText(),
                    productName.getText(),
                    price.getText()
            );

            System.out.println("Bill Generated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}