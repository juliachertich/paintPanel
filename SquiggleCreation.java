package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Handles the creation of a squiggle using mouse events
 */
public class SquiggleCreation implements ShapeCreation {
    private Squiggle prev = null;
    private static final Point stop = new Point(Double.NaN, Double.NaN);

    /**
     * Generates the creation of a new squiggle when mouse is pressed
     * @param mouseEvent the mouse press event
     * @param model the PaintModel to update
     */
    @Override
    public void mousePressed(MouseEvent mouseEvent, PaintModel model) {
        prev = new Squiggle();
        prev.addPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
        Color color = model.getColor();
        double thickness = model.getThickness();
        prev.setColor(color);
        prev.setThickness(thickness);
        model.changed();
    }

    /**
     * Updates the squiggle as the mouse is being dragged
     * @param mouseEvent the mouse drag event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseDragged(MouseEvent mouseEvent, PaintModel model) {
        double newX = mouseEvent.getX();
        double newY = mouseEvent.getY();
        if (prev != null) {
            Point point = new Point(newX, newY);
            prev.addPoint(point);
        }
        model.changed();
    }

    /**
     * Finalizes and adds the squiggle to the model when the mouse is released
     * @param mouseEvent the mouse released event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseReleased(MouseEvent mouseEvent, PaintModel model) {
        prev.addPoint(stop);
        model.addShape(prev);
        prev = null;
        model.changed();
    }

    /**
     * Gets the current squiggle for preview purposes
     * @return the squiggle being created, or null if no rectangle is in progress
     */
    @Override
    public Drawable getPreview() { return prev; }
}
