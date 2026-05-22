package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        //Creamos la comboBox para hacer una lista con las opciones que tenemos
        ComboBox<String> desplegable = new ComboBox<>();
        desplegable.getItems().addAll("Java", "Python", "C++", "SQL");

        Button boton = new Button("Ver selección");
        Label etiqueta = new Label();
//Creamos que si se da al boton y la seleccion no es nula que la etiqueta muestre informacion
        boton.setOnAction(event -> {
            String seleccion = desplegable.getValue();
            if (seleccion != null) {
                etiqueta.setText("Has seleccionado: " + seleccion);
            }
        });

        VBox layout = new VBox(10, desplegable, boton, etiqueta);
        Scene scene = new Scene(layout, 300, 200);

        primaryStage.setTitle("Ejercicio 10");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}