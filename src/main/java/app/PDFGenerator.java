package app;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;

public class PDFGenerator {

    public static void generate(String customer, String product, String price) {
        try {

            FileChooser fileChooser = new FileChooser();

            fileChooser.setTitle("Save Invoice");

            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("PDF Files", "*.pdf")
            );

            fileChooser.setInitialFileName("invoice.pdf");

            File file = fileChooser.showSaveDialog(new Stage());

            if (file != null) {

                Document doc = new Document();

                PdfWriter.getInstance(doc, new FileOutputStream(file));

                doc.open();

                doc.add(new Paragraph("Billing Invoice"));
                doc.add(new Paragraph("Customer: " + customer));
                doc.add(new Paragraph("Product: " + product));
                doc.add(new Paragraph("Price: ₹" + price));

                doc.close();

                System.out.println("Saved at: " + file.getAbsolutePath());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}