package java7_2.View;

import java7_2.Application.ConverterController;
import java7_2.Dao.CurrencyDao;
import java7_2.Entity.Currencies;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;


public class CurrencyView extends Application {
    private Label resultLabel = new Label("");
    private ConverterController controller;
    public TextField amountTwo = new TextField();
    public TextField amountOne = new TextField();
    private ComboBox<String> comboBox1 = new ComboBox<>();
    private ComboBox<String> comboBox2 = new ComboBox<>();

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

    public void start(Stage window) {
        this.controller = new ConverterController(this, new CurrencyDao());
        List<String> allCurrencies = new ArrayList<>();
        try {
            allCurrencies = controller.getAllAbbreviations();
        } catch (RuntimeException e) {
            showMessage("ERROR: Could not load currencies. Database may be unavailable.");
        }

        comboBox1.getItems().addAll(allCurrencies);
        comboBox2.getItems().addAll(allCurrencies);

        Button clearBtn = new Button("Clear");
        Button convertButton = new Button("Convert");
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

        gridPane.add(convertButton, 0, 4);
        gridPane.add(clearBtn, 5, 4);

        Scene scene = new Scene(gridPane, 430, 300);
        window.setTitle("Currency Converter");
        window.setScene(scene);
        window.show();

    }
}
