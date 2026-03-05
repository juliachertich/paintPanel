package ca.utoronto.utm.assignment2.paint;

import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;

public class ThicknessChooserPanel extends VBox {
    private View view;

    /**
     * Creates the thickness slider used to pick the line thickness.
     * When the slider is moved, it sends the selected value to the view,
     * which updates the current drawing thickness.
     *
     * @param view
     */
    public ThicknessChooserPanel(View view) {
        this.view = view;

        Slider slider = new Slider(1, 20, 1);
        Label label1 = new Label("1");
        label1.setMinWidth(14.75);
        Label label2 = new Label("Line Thickness");


        slider.setOnMouseReleased(e -> {
            double value = slider.getValue();
            view.setThickness(value);
            label1.setText(Integer.toString((int) value));
        });

        VBox vBox = new VBox();
        HBox hbox = new HBox();
        hbox.getChildren().addAll(slider, label1);
        vBox.getChildren().addAll(label2, hbox);

        this.setSpacing(5);
        this.getChildren().addAll(vBox);
    }
}