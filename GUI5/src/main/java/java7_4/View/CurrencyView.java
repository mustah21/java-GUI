package java7_4.View;

import java7_4.Application.ConverterController;
import java7_4.Dao.CurrencyDao;
import java7_4.Dao.TransactionDao;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.awt.*;
import java.util.*;

import java.util.ArrayList;
import java.util.List;


public class CurrencyView extends Application {
    private Label resultLabel = new Label("");
    private ConverterController controller;
    public TextField amountTwo = new TextField();
    public TextField amountOne = new TextField();
    private ComboBox<String> comboBox1 = new ComboBox<>();
    private ComboBox<String> comboBox2 = new ComboBox<>();
    public Button saveButton;


    public void showMessage(String text) {
        resultLabel.setText(text);
    }

    public void setAmountTwo(int text) {
        amountTwo.setText(String.valueOf(text));
    }

    public void setAmountOne(int text) {
        amountOne.setText(String.valueOf(text));
    }

    public String getAmountTwo() {
        return amountTwo.getText();
    }

    public String getAmountOne() {
        return amountOne.getText();
    }

    public void clearFields() {
        amountOne.setText("");
        amountTwo.setText("");
    }

    public String getSourceCurrency() {
        return comboBox1.getValue();
    }

    public String getTargetCurrency() {
        return comboBox2.getValue();
    }

    private void showAddCurrencyStage() {
        Stage newStage = new Stage();
        newStage.initModality(Modality.APPLICATION_MODAL); //chatgpt did this idk what this means
        newStage.setTitle("Add New Currency");

        TextField abbrField = new TextField();
        abbrField.setPromptText("Currency abbreviation");

        TextField rateField = new TextField();
        rateField.setPromptText("Rate to USD (only)");

        Button saveButton = new Button("Save");
        Button cancelButton = new Button("Cancel");

        Label messageLabel = new Label();

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(10);
        grid.setHgap(10);

        grid.add(new Label("Abbreviation:"), 0, 0);
        grid.add(abbrField, 1, 0);

        grid.add(new Label("Rate:"), 0, 1);
        grid.add(rateField, 1, 1);

        grid.add(saveButton, 0, 3);
        grid.add(cancelButton, 1, 3);

        grid.add(messageLabel, 0, 4, 2, 1);

        saveButton.setOnAction(event -> {
            try {
                String abbr = abbrField.getText().trim();
                double rate = Double.parseDouble(rateField.getText());

                controller.handleAddCurrency(abbr, rate);
                newStage.close();

            } catch (NumberFormatException e) {
                messageLabel.setText("Rate must be numeric.");
            }
        });

        cancelButton.setOnAction(e -> newStage.close());

        Scene scene = new Scene(grid, 350, 200);
        newStage.setScene(scene);
        newStage.showAndWait();
    }


    public void refreshCurrencyList(List<String> abbreviations) {
        comboBox1.getItems().setAll(abbreviations);
        comboBox2.getItems().setAll(abbreviations);
    }

    public void start(Stage window) {
        this.controller = new ConverterController(this, new CurrencyDao(), new TransactionDao());
        List<String> allCurrencies = new ArrayList<>();
        try {
            allCurrencies = controller.getAllAbbreviations();
        } catch (RuntimeException e) {
            e.printStackTrace();
            showMessage("ERROR: Could not load currencies. Database may be unavailable.");
        }

        comboBox1.getItems().addAll(allCurrencies);
        comboBox2.getItems().addAll(allCurrencies);

        Button clearBtn = new Button("Clear");
        Button convertButton = new Button("Convert");
        Button addBtn = new Button("Add Currency");
        convertButton.setPrefWidth(315);


        amountOne.setPromptText("Enter amount");
        amountTwo.setPromptText("Enter amount");

        amountOne.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*(\\.\\d*)?")) {
                return change;
            }
            return null;
        }));
        amountTwo.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*(\\.\\d*)?")) {
                return change;
            }
            return null;
        }));


        comboBox1.setValue("USD");
        comboBox2.setValue("EUR");

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(15);
        gridPane.setVgap(10);

        gridPane.add(amountOne, 0, 1);
        gridPane.add(comboBox1, 0, 2);
        gridPane.add(amountTwo, 1, 1);
        gridPane.add(comboBox2, 1, 2);
        gridPane.add(resultLabel, 0, 5);


        GridPane.setColumnSpan(convertButton, 6);

        convertButton.setOnAction(event -> {
            controller.handleConvertAction();
        });

        clearBtn.setOnAction(event -> {
            controller.handleClear();
        });

        addBtn.setOnAction(event -> {
            showAddCurrencyStage();
        });

        gridPane.add(convertButton, 0, 4);
        gridPane.add(clearBtn, 5, 1);
        gridPane.add(addBtn, 5, 4);


        Scene scene = new Scene(gridPane, 600, 300);
        window.setTitle("Currency Converter");
        window.setScene(scene);
        window.show();

    }
}

