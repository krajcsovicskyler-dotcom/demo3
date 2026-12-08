
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    private static final String MAROON = "#7a1f35";
    private static final String LIGHT = "#f5e9ec";   // light maroon tint for backgrounds
    private Stage window;

    public void start(Stage stage) {
        window = stage;
        window.setTitle("Ski and Snowboard Service");
        showMenu();
        window.show();
    }

    // makes a button with a maroon background
    private Button button(String text) {
        Button b = new Button(text);
        b.setStyle("-fx-background-color: " + MAROON + "; -fx-text-fill: white;");
        return b;
    }

    // adds padding and the light maroon background to a screen
    private void tint(VBox box) {
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: " + LIGHT + ";");
    }

    private TextField field(String prompt) {
        TextField f = new TextField();
        f.setPromptText(prompt);
        return f;
    }

    private void showMenu() {
        Button salesButton = button("Salesperson");
        Button techButton = button("Technician");
        salesButton.setOnAction(e -> showSales());
        techButton.setOnAction(e -> showTech());
        VBox menu = new VBox(15, salesButton, techButton);
        menu.setAlignment(Pos.CENTER);
        tint(menu);
        window.setScene(new Scene(menu, 500, 400));
    }

    // Salesperson
    private void showSales() {
        TextField dueField = field("Due date");
        TextField salesField = field("Salesperson");
        TextField phoneField = field("Customer phone");
        ComboBox<String> itemBox = new ComboBox<String>();
        itemBox.getItems().addAll("Ski", "Snowboard");
        itemBox.setValue("Ski");
        TextField brandField = field("Brand");
        TextField modelField = field("Model");
        TextField sizeField = field("Size (cm)");
        TextField bindBrandField = field("Binding brand");
        TextField bindModelField = field("Binding model");
        TextField bootBrandField = field("Boot brand (skis only)");
        TextField bootModelField = field("Boot model (skis only)");
        TextField bootSizeField = field("Boot size (skis only)");
        TextField workField = field("Work needed");
        Label message = new Label();
        ListView<Ticket> list = new ListView<Ticket>();
        list.setPrefHeight(150);
        list.getItems().addAll(TicketList.tickets);

        Button save = button("Save order");
        save.setOnAction(e -> {
            if (workField.getText().isEmpty()) {
                message.setText("Enter the work needed.");
                return;
            }
            try {
                OrderInfo info = new OrderInfo();
                info.setDate("");
                info.setDueDate(dueField.getText());
                info.setSalesPerson(salesField.getText());
                info.setCustomerPhoneNumber(phoneField.getText());
                int size = Integer.parseInt(sizeField.getText());
                String type;
                String text;
                if (itemBox.getValue().equals("Ski")) {
                    int bootSize = Integer.parseInt(bootSizeField.getText());
                    Ski ski = new Ski(brandField.getText(), modelField.getText(), size,
                            bindBrandField.getText(), bindModelField.getText(),
                            bootBrandField.getText(), bootModelField.getText(), bootSize);
                    type = "Ski";
                    text = "Ski: " + ski.getSkiBrand() + " " + ski.getSkiModel() + ", " + ski.getSkiSize() + " cm"
                            + "\nBinding: " + ski.getBindingBrand() + " " + ski.getBindingModel()
                            + "\nBoots: " + ski.getBootBrand() + " " + ski.getBootModel()
                            + ", size " + ski.getBootSize();
                } else {
                    SnowBoard board = new SnowBoard(brandField.getText(), modelField.getText(), size,
                            bindBrandField.getText(), bindModelField.getText());
                    type = "Snowboard";
                    text = "Snowboard: " + board.getSnowBoardBrand() + " " + board.getSnowBoardModel()
                            + ", " + board.getSnowBoardSize() + " cm"
                            + "\nBinding: " + board.getBindingBrand() + " " + board.getBindingModel();
                }
                TicketList.tickets.add(new Ticket(TicketList.tickets.size() + 1, info, type,
                        text, workField.getText()));
                list.getItems().setAll(TicketList.tickets);
                message.setText("Saved.");
            } catch (NumberFormatException ex) {
                message.setText("Sizes must be whole numbers.");
            }
        });

        Button back = button("Main menu");
        back.setOnAction(e -> showMenu());

        VBox form = new VBox(8, back, dueField, salesField, phoneField, itemBox, brandField, modelField,
                sizeField, bindBrandField, bindModelField, bootBrandField, bootModelField, bootSizeField,
                workField, save, message, list);
        tint(form);
        ScrollPane scroll = new ScrollPane(form);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: " + LIGHT + ";");
        window.setScene(new Scene(scroll, 500, 700));
    }

    // Technician
    private void showTech() {
        ListView<Ticket> list = new ListView<Ticket>();
        list.getItems().addAll(TicketList.tickets);
        TextArea details = new TextArea();
        details.setEditable(false);

        list.setOnMouseClicked(e -> {
            Ticket t = list.getSelectionModel().getSelectedItem();
            if (t != null) {
                details.setText(t.getDetails());
            }
        });

        Button done = button("Mark done");
        done.setOnAction(e -> setStatus(list, details, "Done"));
        Button problem = button("Problem");
        problem.setOnAction(e -> setStatus(list, details, "Problem"));

        Button back = button("Main menu");
        back.setOnAction(e -> showMenu());

        VBox page = new VBox(10, back, list, details, done, problem);
        tint(page);
        window.setScene(new Scene(page, 500, 600));
    }

    private void setStatus(ListView<Ticket> list, TextArea details, String status) {
        Ticket t = list.getSelectionModel().getSelectedItem();
        if (t != null) {
            t.setStatus(status);
            list.getItems().setAll(TicketList.tickets);
            details.setText(t.getDetails());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
