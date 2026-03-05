package ca.utoronto.utm.assignment2.paint;

import javafx.geometry.Insets;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/**
 * ColorChooserPanel extends VBox and provides a clear selection of
 * colors for the user to choose from.
 */
public class ColorChooserPanel extends VBox {

        private View view;
        private ColorPicker colorPicker;

    /**
     * Create new ColorChooserPanel with the specified view
     * @param view the View where to display
     */
    public ColorChooserPanel(View view) {
            this.view = view;

            Label colorLabel = new Label("Colors");
            this.colorPicker = new ColorPicker(Color.BLACK); // default color

            VBox colorBox = new VBox(5);
            colorBox.setPadding(new Insets(10));

            Label selectedColorLabel = new Label("Black");

            Color[] colors =  {
                    Color.BLACK, Color.WHITE, Color.RED, Color.ORANGE, Color.YELLOW,
                    Color.GREEN, Color.BLUE, Color.PURPLE, Color.PINK,
            };

            for (Color c: colors) {
                javafx.scene.shape.Rectangle box = new javafx.scene.shape.Rectangle(20, 20, c);
                box.setStroke(Color.GRAY);

                box.setOnMouseClicked(e -> {
                    view.getPaintModel().setColor(c);
                    selectedColorLabel.setText(colorName(c));
                });

                colorBox.getChildren().add(box);
            }

            this.setSpacing(10);
            this.getChildren().addAll(colorLabel, colorBox, selectedColorLabel);
        }

    /**
     * Return color from hex to string
     * @param c the color
     * @return the color in string form
     */
    public static String colorName(Color c) {
            if (c.equals(Color.RED)) { return "Red"; }
            if (c.equals(Color.ORANGE)) { return "Orange"; }
            if (c.equals(Color.YELLOW)) { return "Yellow"; }
            if (c.equals(Color.GREEN)) { return "Green"; }
            if (c.equals(Color.BLUE)) { return "Blue"; }
            if (c.equals(Color.PINK)) { return "Pink"; }
            if (c.equals(Color.PURPLE)) { return "Purple"; }
            if (c.equals(Color.BLACK)) { return "Black"; }
            if (c.equals(Color.WHITE)) { return "White"; }
            return "Unknown";
        }
}
