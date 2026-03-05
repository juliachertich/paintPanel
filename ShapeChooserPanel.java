package ca.utoronto.utm.assignment2.paint;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.GridPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class ShapeChooserPanel extends GridPane implements EventHandler<ActionEvent> {

        private View view;
        private List<Button> buttons = new ArrayList<>();

        public ShapeChooserPanel(View view) {

            this.view = view;
            String[] shapeNames = {"Circle", "Rectangle", "Square", "Squiggle", "Polyline", "Oval", "Triangle"};
            String[] iconFiles = {"circle.png", "rectangle.png", "square.png", "squiggle.png", "polyline.png", "oval.png", "triangle.png"};

            int row = 0;
            for (int i = 0; i < shapeNames.length; i++) {
                ImageView shapeIcon = new ImageView(new Image(Objects.requireNonNull(getClass().
                        getResourceAsStream("/icons/" + iconFiles[i]))));
                shapeIcon.setFitWidth(25);
                shapeIcon.setFitHeight(25);

                Button button = new Button();
                button.setGraphic(shapeIcon);
                button.setUserData(shapeNames[i]);
                button.setMinWidth(100);
                button.setOnAction(this);

                Tooltip.install(button, new Tooltip("Shape " + shapeNames[i])); // hover popup text

                buttons.add(button); // Add to the list
                this.add(button, 0, row);
                row++;
            }
        }


        @Override
        public void handle(ActionEvent event) {
            String name = (String) ((Button) event.getSource()).getUserData(); // text of the button clicked

            view.setMode(name);

            Button button = (Button) event.getSource(); // which button was clicked
            for (Button b : buttons) {
                if (b == button) {
                    b.setBackground(Background.fill(Color.DARKGRAY)); // highlight the one selected
                    b.setTextFill(Color.WHITE);
                    b.setBorder(new Border(new BorderStroke(
                            Color.web("#10a2bc"),
                            BorderStrokeStyle.SOLID, null,
                            new BorderWidths(1.5))
                    ));
                } else {
                    b.setBackground(Background.EMPTY); // keep it the same if not selected
                    b.setTextFill(Color.BLACK);
                    b.setBorder(Border.EMPTY);
                }
            }
            System.out.println(name);
        }
}


