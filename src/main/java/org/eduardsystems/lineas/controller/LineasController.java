package org.eduardsystems.lineas.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.shape.Line;


public class LineasController {

    @FXML
    private Button btnVerLineas;

    @FXML
    public void onDraw(ActionEvent actionEvent) {
        Line line = new Line();
        line.setStartX(100.0);
        line.setStartY(150.0);
        line.setEndX(500.0);
        line.setEndY(150.0);
        Group root = new Group(line);
        btnVerLineas.getScene().setRoot(root);
    }
}
