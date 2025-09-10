import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

/**
 * Devin Hamilton
 * The SalesPane class creates a sales calculator interface
 * that calculates discounted prices and sales tax.
 */
public class SalesPane extends BorderPane {

    // UI components
    private TextField txtOriginalPrice = new TextField();  // Input field for original price
    private TextField txtPercentageOff = new TextField();  // Input field for discount percentage
    private Label lblTop = new Label("Sales Calculator");  // Title label
    private Label lblTax = new Label("$0.00");            // Display field for calculated tax
    private Label lblFinalPrice = new Label("$0.00");     // Display field for final price
    private Button btnReset = new Button("Reset");        // Button to reset all fields
    private Button btnCalc = new Button("Calc");          // Button to perform calculation
    private Button btnClose = new Button("Close");        // Button to close application

    
    public SalesPane(){
        // Create layout containers
        GridPane gridPane = new GridPane();  // Grid for form layout
        HBox hbox = new HBox();             // Horizontal box for buttons
        
        // Add form fields to the grid
        gridPane.add(new Label("Original Price:"),0,0);    // Label in column 0, row 0
        gridPane.add(txtOriginalPrice,1,0);               // Text field in column 1, row 0
        gridPane.add(new Label("Percentage Off:"),0,1);    // Label in column 0, row 1
        gridPane.add(txtPercentageOff,1,1);               // Text field in column 1, row 1
        gridPane.add(new Label("Total Sales Tax (7.5%):"),0,2);  // Label in column 0, row 2
        gridPane.add(lblTax,1,2);                         // Tax display in column 1, row 2
        gridPane.add(new Label("Total Price:"),0,3);       // Label in column 0, row 3
        gridPane.add(lblFinalPrice,1,3);                  // Final price display in column 1, row 3

        // Add all buttons to the horizontal box
        hbox.getChildren().addAll(btnReset,btnCalc,btnClose);

        // Set up the BorderPane layout
        this.setTop(lblTop);           // Title at the top
        this.setCenter(gridPane);      // Form in the center
        this.setBottom(hbox);          // Buttons at the bottom
        
        // Set alignments for UI components
        hbox.setAlignment(Pos.CENTER);      // Center-align the buttons
        gridPane.setAlignment(Pos.CENTER);  // Center-align the form
        lblTop.setAlignment(Pos.CENTER);    // Center-align the title
        
        // Set up event handlers for buttons
        btnCalc.setOnAction(new CalcHandler());  // Custom handler for calculation
        
        // 
        btnReset.setOnAction(e -> {
            txtOriginalPrice.setText("");    // Clear original price
            txtPercentageOff.setText("");   // Clear percentage off
            lblTax.setText("$0.00");        // Reset tax display
            lblFinalPrice.setText("$0.00"); // Reset final price display
        });
        
        btnClose.setOnAction(e -> System.exit(0));  // Exit the application
    }

    /**
     * Private inner class that handles calculation when the Calc button is clicked
     */
    private class CalcHandler implements EventHandler<ActionEvent>{

        @Override
        public void handle(ActionEvent event) {
            
            double originalPrice = Double.parseDouble(txtOriginalPrice.getText());
            double percentageOff = Double.parseDouble(txtPercentageOff.getText());
            
            // Calculate discounted price
            double finalPrice = originalPrice - (originalPrice * percentageOff / 100);
            
            // Calculate sales tax (7.5%)
            double tax = finalPrice * 0.075;
            
            // Update the display labels with formatted currency values
            lblTax.setText("$" + String.format("%.2f", tax));
            lblFinalPrice.setText("$" + String.format("%.2f", finalPrice + tax));
        }
    }
}
