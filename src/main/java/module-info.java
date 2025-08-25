module org.eduardsystems.lineas {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens org.eduardsystems.lineas to javafx.fxml;
    exports org.eduardsystems.lineas;
    exports org.eduardsystems.lineas.controller;
    opens org.eduardsystems.lineas.controller to javafx.fxml;
}