public class ControlPanle extends VBox{
    private final Label instructionLabel;
    private final TextField inputField;
    private final Button setButton;
    private final Label messageLabel;
    private final Model model;

    public ControlPanel(Model model) {
        this.model = model;

        instructionLabel = new Label("Enter an integer:");
        inputField = new TextField();
        setButton = new Button("Set Value");
        messageLabel = new Label("");

        getChildren().addAll(instructionLabel, inputField, setButton, messageLabel);

        setButton.setOnAction(event -> {
            try {
                int newValue = Integer.parseInt(inputField.getText());
                model.setValue(newValue);
                messageLabel.setText("Value updated.");
            } catch (NumberFormatException exception) {
                messageLabel.setText("Invalid integer.");
            }
        });
    }
}
