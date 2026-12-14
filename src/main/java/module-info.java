module ec.edu.epn.calculadorafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens ec.edu.epn.calculadorafx to javafx.fxml;
    exports ec.edu.epn.calculadorafx;
}