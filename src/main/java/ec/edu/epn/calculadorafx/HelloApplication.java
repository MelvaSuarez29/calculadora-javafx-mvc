package ec.edu.epn.calculadorafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class HelloApplication extends Application {

    private TextField calculadora = new TextField("0");
    private double numero = 0;
    private String operador = "";
    private boolean limpiarPantalla = false;

    @Override
    public void start(Stage stage) {
        calculadora.setEditable(false);
        calculadora.setAlignment(Pos.CENTER_RIGHT);
        calculadora.setPrefHeight(60);

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(30, 30, 30, 30));

        String[] botones = {
                "C", "/", "*", "-",
                "7", "8", "9", "+",
                "4", "5", "6", ".",
                "1", "2", "3", "=",
                "0"
        };
        int fila = 0, col = 0;
        for (String boton : botones) {
            Button btn = new Button(boton);
            btn.setOnAction(e -> presionar(boton));
            if (boton.equals("0")) {
                btn.setPrefSize(255, 60);
                grid.add(btn, 0, fila, 4, 1);
            } else {
                btn.setPrefSize(60, 60);
                grid.add(btn, col, fila);
                col++;
                if (col == 4) {
                    col = 0;
                    fila++;
                }
            }
        }
        VBox root = new VBox(10, calculadora, grid);
        root.setPadding(new Insets(10));

        stage.setTitle("Calculadora - POO JavaFx - MS");
        stage.setScene(new Scene(root, 350, 420));
        stage.show();
    }
    private void presionar(String bt) {
        switch (bt) {
            case "C":
                calculadora.setText("0");
                numero = 0;
                operador = "";
                limpiarPantalla = false;
                break;

            case "+": case "-": case "*": case "/":
                if (!operador.isEmpty() && !limpiarPantalla) {
                    double actual = Double.parseDouble(calculadora.getText());
                    numero = redondear(calcular(actual));
                    calculadora.setText(mostrar(numero));
                } else {
                    numero = Double.parseDouble(calculadora.getText());
                }
                operador = bt;
                limpiarPantalla = true;
                break;
            case "=":
                if (operador.isEmpty()) break;
                double valor = Double.parseDouble(calculadora.getText());
                double resultado = redondear(calcular(valor));
                calculadora.setText(mostrar(resultado));
                operador = "";
                limpiarPantalla = true;
                break;
            case ".":
                if (limpiarPantalla || calculadora.getText().equals("0")) {
                    calculadora.setText("0.");
                    limpiarPantalla = false;
                } else if (!calculadora.getText().contains(".")) {
                    calculadora.setText(calculadora.getText() + ".");
                }
                break;
            default:
                if (calculadora.getText().equals("0") || limpiarPantalla) {
                    calculadora.setText(bt);
                    limpiarPantalla = false;
                } else {
                    calculadora.setText(calculadora.getText() + bt);
                }
        }
    }
    private double calcular(double actual) {
        if (operador.equals("+")) return numero + actual;
        if (operador.equals("-")) return numero - actual;
        if (operador.equals("*")) return numero * actual;
        if (operador.equals("/")) return actual == 0 ? 0 : numero / actual;
        return actual;
    }
    private double redondear(double n) {
        return Math.round(n * 1e10) / 1e10;
    }

    private String mostrar(double n) {
        return n == (long) n ? String.valueOf((long) n) : String.valueOf(n);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
