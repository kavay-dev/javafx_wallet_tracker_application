import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Main extends Application {
    private static final String APPLICATION_TITLE = "SmartWallet: AI-Enhanced Budget Guardian";
    private static final int WINDOW_WIDTH = 1400;
    private static final int WINDOW_HEIGHT = 800;

    /**
     * 
     * @param primaryStage The primary stage for this application
     */
    @Override
    public void start(Stage primaryStage) {
        try {
            DashboardController controller = new DashboardController();

            BorderPane root = new BorderPane();
            root.setStyle("-fx-background-color: #1a1a1a;");

            VBox leftPanel = controller.buildInputPanel();
            VBox centerPanel = controller.buildDisplayPanel();
            VBox rightPanel = controller.buildGuardianPanel();

            leftPanel.setPrefWidth(320);
            leftPanel.setMaxWidth(320);
            rightPanel.setPrefWidth(320);
            rightPanel.setMaxWidth(320);

            root.setLeft(leftPanel);
            root.setCenter(centerPanel);
            root.setRight(rightPanel);

            Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
            applyGlobalStyles(scene);

            primaryStage.setTitle(APPLICATION_TITLE);
            primaryStage.setScene(scene);
            primaryStage.setOnCloseRequest(event -> {
                System.out.println("Application closing. Saving data...");
            });

            primaryStage.show();
            primaryStage.setMinWidth(1000);
            primaryStage.setMinHeight(600);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Apply global CSS styling to the application
     * Implements dark theme with emerald/cyan accents
     * 
     * @param scene The scene to style
     */
    private void applyGlobalStyles(Scene scene) {
        String styleSheet = "* {\n" +
                "    -fx-font-family: 'Segoe UI', Arial, sans-serif;\n" +
                "}\n" +
                ".root {\n" +
                "    -fx-background-color: #1a1a1a;\n" +
                "}\n" +
                ".button {\n" +
                "    -fx-padding: 10px 20px;\n" +
                "    -fx-font-size: 13px;\n" +
                "    -fx-border-radius: 4;\n" +
                "    -fx-text-fill: white;\n" +
                "    -fx-focus-traversable: false;\n" +
                "}\n" +
                ".button:hover {\n" +
                "    -fx-opacity: 0.85;\n" +
                "}\n" +
                ".button:pressed {\n" +
                "    -fx-scale-x: 0.98;\n" +
                "    -fx-scale-y: 0.98;\n" +
                "}\n" +
                ".text-field {\n" +
                "    -fx-control-inner-background: #2a2a2a;\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "    -fx-font-size: 13px;\n" +
                "    -fx-padding: 10px;\n" +
                "    -fx-border-color: #404040;\n" +
                "    -fx-border-width: 1;\n" +
                "}\n" +
                ".text-field:focused {\n" +
                "    -fx-border-color: #00d4ff;\n" +
                "    -fx-border-width: 2;\n" +
                "}\n" +
                ".combo-box {\n" +
                "    -fx-control-inner-background: #2a2a2a;\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "    -fx-font-size: 13px;\n" +
                "    -fx-padding: 10px;\n" +
                "}\n" +
                ".combo-box-popup .list-view {\n" +
                "    -fx-control-inner-background: #2a2a2a;\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "}\n" +
                ".list-view {\n" +
                "    -fx-control-inner-background: #2a2a2a;\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "    -fx-padding: 5;\n" +
                "}\n" +
                ".list-cell {\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "    -fx-padding: 5px;\n" +
                "    -fx-background-color: #2a2a2a;\n" +
                "    -fx-border-color: transparent;\n" +
                "}\n" +
                ".list-cell:filled:selected {\n" +
                "    -fx-background-color: #00d4ff;\n" +
                "    -fx-text-fill: #1e1e1e;\n" +
                "}\n" +
                ".list-cell:filled:selected:focused {\n" +
                "    -fx-background-color: #00d4ff;\n" +
                "}\n" +
                ".separator {\n" +
                "    -fx-border-color: #404040;\n" +
                "}\n" +
                ".label {\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "    -fx-font-size: 12px;\n" +
                "}\n" +
                ".alert {\n" +
                "    -fx-graphic-text-gap: 11;\n" +
                "}\n" +
                ".dialog-pane {\n" +
                "    -fx-background-color: #2a2a2a;\n" +
                "}\n" +
                ".dialog-pane .header-panel {\n" +
                "    -fx-background-color: #1e1e1e;\n" +
                "}\n" +
                ".dialog-pane > .content {\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "}\n" +
                ".dialog-pane .label {\n" +
                "    -fx-text-fill: #ffffff;\n" +
                "}";

        scene.getStylesheets().add("data:text/css," + encodeCSS(styleSheet));
    }

    /**
     * Encode CSS string for use in stylesheet URI
     * 
     * @param css The CSS string to encode
     * @return Encoded CSS string
     */
    private String encodeCSS(String css) {
        return css.replaceAll("\n", "%0A").replaceAll("\"", "%22").replaceAll("'", "%27");
    }

    /**
     * Main method - Entry point for Java application
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
