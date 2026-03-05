package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

public interface ShapeCreation {
    void mousePressed(MouseEvent mouseEvent, PaintModel model);
    default void mouseReleased(MouseEvent mouseEvent, PaintModel model) {}
    default void mouseDragged(MouseEvent mouseEvent, PaintModel model) {}
    default void mouseMoved(MouseEvent mouseEvent, PaintModel model) {}
    default void setFillStyle(String style) {}
    default void setThickness(double level) {}

    default Drawable getPreview() {
        return null;
    }
}
