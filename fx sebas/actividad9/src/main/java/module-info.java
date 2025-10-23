module co.edu.poli {
    requires javafx.controls;
    requires javafx.fxml;

    opens co.edu.poli to javafx.fxml;
    exports co.edu.poli;
}
