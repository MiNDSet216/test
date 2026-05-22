public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Model model = new Model(0);

        NumberView leftView = new NumberView("View A", model);
        NumberView rightView = new NumberView("View B", model);
        ControlPanel controlPanel = new ControlPanel(model);

        HBox root = new HBox();
        root.setSpacing(20);
        root.getChildren().addAll(leftView, rightView, controlPanel);

        Scene scene = new Scene(root, 500, 200);

        primaryStage.setTitle("MVC + Observer Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
