import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.List;


public class DashboardController {
    private ObservableList<String> expensesList;
    private List<Expense> expenses;
    private double totalSpending = 0;
    private double budgetLimit = 1000.0; 
    private static final String[] CATEGORIES = {"Food", "Transport", "Entertainment", "Utilities", "Healthcare", "Other"};


    private TextField nameField;
    private TextField amountField;
    private TextField budgetField;
    private ComboBox<String> categoryComboBox;
    private ListView<String> historyListView;
    private Label totalLabel;
    private Label budgetLabel;
    private Label budgetDisplayLabel;
    private Label remainingLabel;
    private Label guardianLabel;
    private Label progressLabel;
    private Label percentLabel;
    private Rectangle progressBar;
    private Button addButton;
    private Button clearButton;
    private Button saveButton;
    private Button setBudgetButton;


    public DashboardController() {
        expensesList = FXCollections.observableArrayList();
        expenses = DataHandler.loadExpenses();


        for (Expense exp : expenses) {
            totalSpending += exp.getAmount();
            expensesList.add(exp.toString());
        }
    }

    /**
     * Build the Left Panel (Input Panel)
     * Contains input fields for expense entry and budget management
     * 
     * @return VBox containing the input panel
     */
    public VBox buildInputPanel() {
        VBox inputPanel = new VBox(12);
        inputPanel.setPadding(new Insets(20));
        inputPanel.setStyle("-fx-border-color: #2a2a2a; -fx-border-width: 0 1 0 0; -fx-background-color: #1e1e1e;");
        inputPanel.setSpacing(15);

       
        VBox budgetSection = createBudgetSection();
        
        Separator sep1 = new Separator();
        sep1.setStyle("-fx-text-fill: #404040;");

        
        Label titleLabel = new Label("Add Expense");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #00d4ff;");

        
        Label nameLabel = new Label("Expense Name:");
        nameLabel.setStyle("-fx-text-fill: #b0b0b0; -fx-font-size: 11px; -fx-font-weight: bold;");
        nameField = new TextField();
        nameField.setPromptText("e.g., Coffee, Gas, Movie...");
        styleTextField(nameField);
        nameField.setPrefHeight(38);

        
        Label amountLabel = new Label("Amount ($):");
        amountLabel.setStyle("-fx-text-fill: #b0b0b0; -fx-font-size: 11px; -fx-font-weight: bold;");
        amountField = new TextField();
        amountField.setPromptText("e.g., 25.50");
        styleTextField(amountField);
        amountField.setPrefHeight(38);

        
        Label categoryLabel = new Label("Category:");
        categoryLabel.setStyle("-fx-text-fill: #b0b0b0; -fx-font-size: 11px; -fx-font-weight: bold;");
        categoryComboBox = new ComboBox<>();
        categoryComboBox.setItems(FXCollections.observableArrayList(CATEGORIES));
        categoryComboBox.setValue("Food");
        categoryComboBox.setStyle("-fx-control-inner-background: #2a2a2a; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-padding: 8px; -fx-border-color: #404040; -fx-border-width: 1; -fx-border-radius: 3;");
        categoryComboBox.setPrefHeight(38);

        
        addButton = new Button("Add Expense");
        addButton.setPrefHeight(42);
        addButton.setStyle("-fx-font-size: 13px; -fx-padding: 10px; -fx-background-color: #00d4ff; -fx-text-fill: #000000; -fx-font-weight: bold; -fx-cursor: hand;");
        addButton.setOnAction(createAddExpenseHandler());

        clearButton = new Button("Clear All");
        clearButton.setPrefHeight(42);
        clearButton.setStyle("-fx-font-size: 13px; -fx-padding: 10px; -fx-background-color: #ff6b6b; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-cursor: hand;");
        clearButton.setOnAction(createClearHandler());

        saveButton = new Button("Export Report");
        saveButton.setPrefHeight(42);
        saveButton.setStyle("-fx-font-size: 13px; -fx-padding: 10px; -fx-background-color: #51cf66; -fx-text-fill: #000000; -fx-font-weight: bold; -fx-cursor: hand;");
        saveButton.setOnAction(createSaveHandler());

        
        HBox buttonBox1 = new HBox(10);
        addButton.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(addButton, Priority.ALWAYS);
        buttonBox1.getChildren().add(addButton);

        
        HBox buttonBox2 = new HBox(10);
        clearButton.setMaxWidth(Double.MAX_VALUE);
        saveButton.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(clearButton, Priority.ALWAYS);
        HBox.setHgrow(saveButton, Priority.ALWAYS);
        buttonBox2.getChildren().addAll(clearButton, saveButton);

        
        inputPanel.getChildren().addAll(
                budgetSection,
                sep1,
                titleLabel,
                nameLabel, nameField,
                amountLabel, amountField,
                categoryLabel, categoryComboBox,
                buttonBox1,
                buttonBox2
        );

        
        nameField.setOnKeyPressed(event -> {
            if (event.getCode().toString().equals("ENTER")) {
                addButton.fire();
            }
        });
        amountField.setOnKeyPressed(event -> {
            if (event.getCode().toString().equals("ENTER")) {
                addButton.fire();
            }
        });

        return inputPanel;
    }

    /**
     * Create the budget section with input and set button
     * 
     * @return VBox containing budget controls
     */
    private VBox createBudgetSection() {
        VBox budgetBox = new VBox(10);
        budgetBox.setStyle("-fx-border-color: #00d4ff; -fx-border-width: 2; -fx-border-radius: 5; -fx-background-color: rgba(0,212,255,0.05); -fx-padding: 15;");

        Label budgetTitle = new Label("💰 Set Your Budget");
        budgetTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #00d4ff;");

        
        HBox inputRow = new HBox(8);
        inputRow.setAlignment(Pos.CENTER_LEFT);

        Label budgetLabel2 = new Label("Amount:");
        budgetLabel2.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-min-width: 60;");

        budgetField = new TextField();
        budgetField.setText(String.valueOf((int)budgetLimit));
        budgetField.setPrefWidth(85);
        budgetField.setStyle("-fx-control-inner-background: #2a2a2a; -fx-text-fill: #00d4ff; -fx-font-size: 12px; -fx-font-weight: bold;");
        budgetField.setPrefHeight(32);

        setBudgetButton = new Button("Set");
        setBudgetButton.setPrefWidth(65);
        setBudgetButton.setPrefHeight(32);
        setBudgetButton.setStyle("-fx-font-size: 12px; -fx-padding: 5px 15px; -fx-background-color: #00d4ff; -fx-text-fill: #000000; -fx-font-weight: bold; -fx-cursor: hand; -fx-border-radius: 3;");
        setBudgetButton.setOnAction(createSetBudgetHandler());

        inputRow.getChildren().addAll(budgetLabel2, budgetField, setBudgetButton);

        
        HBox displayRow = new HBox(10);
        displayRow.setAlignment(Pos.CENTER_LEFT);
        displayRow.setStyle("-fx-padding: 8 0 0 0;");

        budgetLabel = new Label(String.format("Current: $%.2f", budgetLimit));
        budgetLabel.setStyle("-fx-text-fill: #51cf66; -fx-font-size: 12px; -fx-font-weight: bold;");

        displayRow.getChildren().add(budgetLabel);

        budgetBox.getChildren().addAll(budgetTitle, inputRow, displayRow);
        return budgetBox;
    }

    /**
     * Style a text field with consistent dark theme
     * 
     * @param field TextField to style
     */
    private void styleTextField(TextField field) {
        field.setStyle("-fx-control-inner-background: #2a2a2a; -fx-text-fill: #ffffff; -fx-prompt-text-fill: #666666; -fx-font-size: 12px; -fx-padding: 10; -fx-border-color: #404040; -fx-border-width: 1; -fx-border-radius: 3;");
    }

    /**
     * Build the Center Panel (Display Panel)
     * Contains ListView to display expense history
     * 
     * @return VBox containing the display panel
     */
    public VBox buildDisplayPanel() {
        VBox displayPanel = new VBox(10);
        displayPanel.setPadding(new Insets(20));
        displayPanel.setStyle("-fx-background-color: #252525;");

        Label titleLabel = new Label("📋 Expense History");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #00d4ff;");

        historyListView = new ListView<>(expensesList);
        historyListView.setStyle("-fx-control-inner-background: #2a2a2a; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-padding: 5;");
        historyListView.setPrefHeight(300);
        VBox.setVgrow(historyListView, Priority.ALWAYS);

        Label statsLabel = new Label("💹 Financial Summary");
        statsLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #00d4ff;");

        totalLabel = new Label("Total Spending: $0.00");
        totalLabel.setStyle("-fx-text-fill: #00d4ff; -fx-font-size: 13px; -fx-font-weight: bold;");

        budgetDisplayLabel = new Label(String.format("Budget: $%.2f", budgetLimit));
        budgetDisplayLabel.setStyle("-fx-text-fill: #51cf66; -fx-font-size: 13px; -fx-font-weight: bold;");

        remainingLabel = new Label("Remaining: $0.00");
        remainingLabel.setStyle("-fx-text-fill: #ffd93d; -fx-font-size: 13px; -fx-font-weight: bold;");

        Separator sep = new Separator();
        sep.setStyle("-fx-text-fill: #404040;");

        displayPanel.getChildren().addAll(
                titleLabel,
                new Separator(),
                historyListView,
                sep,
                statsLabel,
                totalLabel,
                budgetDisplayLabel,
                remainingLabel
        );

        return displayPanel;
    }

    /**
     * Build the Right Panel (Guardian Panel)
     * Shows the virtual guardian with spending status visualization
     * 
     * @return VBox containing the guardian panel
     */
    public VBox buildGuardianPanel() {
        VBox guardianPanel = new VBox(15);
        guardianPanel.setPadding(new Insets(20));
        guardianPanel.setStyle("-fx-border-color: #2a2a2a; -fx-border-width: 0 0 0 1; -fx-background-color: #1e1e1e;");

        Label titleLabel = new Label("🛡️ Smart Guardian");
        titleLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #00d4ff;");

        guardianLabel = new Label("Welcome! 👋\nReady to manage\nyour budget?");
        guardianLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #00d4ff; -fx-wrap-text: true; -fx-alignment: center;");
        guardianLabel.setWrapText(true);
        guardianLabel.setAlignment(Pos.CENTER);

        Label budgetInfoLabel = new Label(String.format("Budget: $%.2f", budgetLimit));
        budgetInfoLabel.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 12px;");
        budgetInfoLabel.setId("guardianBudgetLabel");

        
        progressLabel = new Label("Spending Status: 0%");
        progressLabel.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 12px;");
        progressLabel.setId("progressLabel");

        percentLabel = new Label(String.format("$0.00 / $%.2f", budgetLimit));
        percentLabel.setId("percentLabel");
        percentLabel.setStyle("-fx-text-fill: #51cf66; -fx-font-size: 11px; -fx-font-weight: bold;");

        
        HBox barContainer = new HBox();
        barContainer.setStyle("-fx-background-color: #404040; -fx-border-color: #00d4ff; -fx-border-width: 1; -fx-border-radius: 3;");
        barContainer.setPrefWidth(220);
        barContainer.setPrefHeight(30);
        barContainer.setAlignment(Pos.CENTER_LEFT);

        
        progressBar = new Rectangle(0, 28);
        progressBar.setFill(Color.web("#51cf66"));
        barContainer.getChildren().add(progressBar);

        guardianPanel.getChildren().addAll(
                titleLabel,
                new Separator(),
                guardianLabel,
                budgetInfoLabel,
                progressLabel,
                percentLabel,
                barContainer
        );

        return guardianPanel;
    }

    /**
     * Create the EventHandler for the Add Expense button
     * Implements validation and expense logic
     * 
     * @return EventHandler for add button
     */
    private EventHandler<ActionEvent> createAddExpenseHandler() {
        return event -> {
            String name = nameField.getText().trim();
            String amountStr = amountField.getText().trim();
            String category = categoryComboBox.getValue();

            
            if (name.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter an expense name!");
                return;
            }

            if (amountStr.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter an amount!");
                return;
            }

            double amount;
            try {
                amount = Double.parseDouble(amountStr);
                if (amount <= 0) {
                    showAlert(Alert.AlertType.ERROR, "Validation Error", "Amount must be greater than 0!");
                    return;
                }
            } catch (NumberFormatException e) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter a valid numeric amount!");
                return;
            }

            
            Expense expense = new Expense(name, amount, category);
            expenses.add(expense);
            totalSpending += amount;
            expensesList.add(expense.toString());

            
            updateTotalLabel();
            updateGuardian();

            
            nameField.clear();
            amountField.clear();
            categoryComboBox.setValue("Food");

            showAlert(Alert.AlertType.INFORMATION, "Success", "Expense added successfully!");
        };
    }

    /**
     * Create the EventHandler for the Clear button
     * Resets all data and UI components
     * 
     * @return EventHandler for clear button
     */
    private EventHandler<ActionEvent> createClearHandler() {
        return event -> {
            Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmAlert.setTitle("Clear Confirmation");
            confirmAlert.setHeaderText("Clear All Data");
            confirmAlert.setContentText("Are you sure you want to clear all expenses? This cannot be undone.");

            if (confirmAlert.showAndWait().get() == ButtonType.OK) {
                expenses.clear();
                expensesList.clear();
                totalSpending = 0;
                nameField.clear();
                amountField.clear();
                categoryComboBox.setValue("Food");
                updateTotalLabel();
                updateGuardian();
                showAlert(Alert.AlertType.INFORMATION, "Success", "All data cleared!");
            }
        };
    }

    /**
     * Create the EventHandler for the Set Budget button
     * Validates and updates the budget limit
     * 
     * @return EventHandler for set budget button
     */
    private EventHandler<ActionEvent> createSetBudgetHandler() {
        return event -> {
            String budgetStr = budgetField.getText().trim();

            if (budgetStr.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter a budget amount!");
                return;
            }

            try {
                double newBudget = Double.parseDouble(budgetStr);
                if (newBudget <= 0) {
                    showAlert(Alert.AlertType.ERROR, "Validation Error", "Budget must be greater than 0!");
                    return;
                }

                budgetLimit = newBudget;
                updateBudgetDisplay();
                updateGuardian();
                updateTotalLabel();
                showAlert(Alert.AlertType.INFORMATION, "Success", "Budget updated to $" + String.format("%.2f", budgetLimit));
            } catch (NumberFormatException e) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter a valid numeric budget!");
            }
        };
    }

    /**
     * Update the budget display labels across all panels
     */
    private void updateBudgetDisplay() {
        budgetLabel.setText(String.format("Current: $%.2f", budgetLimit));
        budgetLabel.setStyle("-fx-text-fill: #51cf66; -fx-font-size: 11px; -fx-font-weight: bold;");

       
        if (remainingLabel != null) {
            double remaining = budgetLimit - totalSpending;
            remainingLabel.setText(String.format("Remaining: $%.2f", remaining));
        }
        
        
        if (budgetDisplayLabel != null) {
            budgetDisplayLabel.setText(String.format("Budget: $%.2f", budgetLimit));
        }

        
        Scene scene = budgetLabel.getScene();
        if (scene != null) {
            for (javafx.scene.Node node : getAllNodes(scene.getRoot())) {
                if (node instanceof Label) {
                    Label label = (Label) node;
                    if (label.getId() != null && label.getId().equals("guardianBudgetLabel")) {
                        label.setText(String.format("Budget: $%.2f", budgetLimit));
                    } else if (label.getId() != null && label.getId().equals("percentLabel")) {
                        label.setText(String.format("$%.2f / $%.2f", totalSpending, budgetLimit));
                    }
                }
            }
        }
    }

    /**
     * Get all nodes in a parent node recursively
     */
    private java.util.List<javafx.scene.Node> getAllNodes(javafx.scene.Node root) {
        java.util.List<javafx.scene.Node> nodes = new java.util.ArrayList<>();
        addAllDescendents(root, nodes);
        return nodes;
    }

    /**
     * Recursively add all descendents of a node
     */
    private void addAllDescendents(javafx.scene.Node parent, java.util.List<javafx.scene.Node> nodes) {
        nodes.add(parent);
        if (parent instanceof javafx.scene.Parent) {
            javafx.scene.Parent parentNode = (javafx.scene.Parent) parent;
            for (javafx.scene.Node child : parentNode.getChildrenUnmodifiable()) {
                addAllDescendents(child, nodes);
            }
        }
    }

    /**
     * Create the EventHandler for the Save/Export button
     * Exports the summary report and saves expense data
     * 
     * @return EventHandler for save button
     */
    private EventHandler<ActionEvent> createSaveHandler() {
        return event -> {
            DataHandler.saveExpenses(expenses);
            DataHandler.exportReport(expenses, totalSpending, budgetLimit);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Report exported and data saved!");
        };
    }

    /**
     * Update the total spending label with current total
     */
    private void updateTotalLabel() {
        double percentage = (totalSpending / budgetLimit) * 100;
        double remaining = budgetLimit - totalSpending;
        
        totalLabel.setText(String.format("Total Spending: $%.2f (%.1f%%)", totalSpending, percentage));
        totalLabel.setStyle("-fx-text-fill: #00d4ff; -fx-font-size: 13px; -fx-font-weight: bold;");
        
        // Update remaining
        if (remainingLabel != null) {
            remainingLabel.setText(String.format("Remaining: $%.2f", remaining));
            remainingLabel.setStyle("-fx-text-fill: #ffd93d; -fx-font-size: 13px; -fx-font-weight: bold;");
        }
        
        // Update budget display
        if (budgetDisplayLabel != null) {
            budgetDisplayLabel.setText(String.format("Budget: $%.2f", budgetLimit));
            budgetDisplayLabel.setStyle("-fx-text-fill: #51cf66; -fx-font-size: 13px; -fx-font-weight: bold;");
        }
    }

    /**
     * Update the guardian based on spending status
     * Changes message and color based on budget percentage
     */
    private void updateGuardian() {
        double percentage = (totalSpending / budgetLimit) * 100;

        if (percentage < 50) {
            guardianLabel.setText("✓ You're Doing Great!\nKeep saving smart!");
            guardianLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #51cf66; -fx-wrap-text: true;");
            progressBar.setFill(Color.web("#51cf66")); // Green
        } else if (percentage < 80) {
            guardianLabel.setText("! Good Spending Pace\nWatch your budget!");
            guardianLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #ffd93d; -fx-wrap-text: true;");
            progressBar.setFill(Color.web("#ffd93d")); // Yellow
        } else if (percentage <= 100) {
            guardianLabel.setText("⚠ Warning:\nApproaching limit!");
            guardianLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #ff8c42; -fx-wrap-text: true;");
            progressBar.setFill(Color.web("#ff8c42")); // Orange
        } else {
            guardianLabel.setText("✕ Budget Exceeded!\nReduce spending!");
            guardianLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #ff6b6b; -fx-wrap-text: true;");
            progressBar.setFill(Color.web("#ff6b6b")); // Red
        }

        // Update progress bar width based on percentage
        double width = Math.min(220, (percentage / 100) * 220);
        progressBar.setWidth(width);

        // Update spending status and percentage labels
        if (progressLabel != null) {
            progressLabel.setText(String.format("Spending Status: %.1f%%", percentage));
        }
        if (percentLabel != null) {
            percentLabel.setText(String.format("$%.2f / $%.2f", totalSpending, budgetLimit));
        }
    }

    /**
     * Display an alert dialog
     * 
     * @param type    Alert type (ERROR, INFORMATION, WARNING)
     * @param title   Alert title
     * @param message Alert message
     */
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
