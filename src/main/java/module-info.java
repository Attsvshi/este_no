module cl.duoc.galdidemo {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.galdidemo to javafx.fxml;
    exports cl.duoc.galdidemo;
}