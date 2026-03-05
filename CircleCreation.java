package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Handles the creation of a circle using mouse events
 */
public class CircleCreation implements ShapeCreation{
    private Point circleCenter;
    private Circle circle;

    /**
     * Initializes the creation of a new circle when mouse is pressed
     * @param mouseEvent the mouse press event
     * @param model the PaintModel to update
     */
    @Override
    public void mousePressed(MouseEvent mouseEvent, PaintModel model) {
        System.out.println("Started Circle");
        Color color = model.getColor();
        double thickness = model.getThickness();
        circleCenter = new Point(mouseEvent.getX(), mouseEvent.getY());
        circle = new Circle(circleCenter, 0, model.getFillStyle(), model.getThickness()); // starting radius is 0
        model.changed();
        this.circle.setColor(color);
        this.circle.setThickness(thickness);
    }

    /**
     * Updates the circle's radius as the mouse is being dragged
     * @param mouseEvent the mouse drag event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseDragged(MouseEvent mouseEvent, PaintModel model) {
        if (circle != null) {
            double dx = mouseEvent.getX() - circleCenter.x;
            double dy = mouseEvent.getY() - circleCenter.y;
            double radius = Math.sqrt(dx*dx + dy*dy);
            circle.setRadius(radius);
            model.changed();
        }
    }

    /**
     * Creates preview of circle at the cursor position
     * @param mouseEvent the mouse move event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseMoved(MouseEvent mouseEvent, PaintModel model) {
        Point point = new Point(mouseEvent.getX(), mouseEvent.getY());
        circle =  new Circle(point, 0, model.getFillStyle(), model.getThickness());
        model.changed();
    }

    /**
     * Finalizes and adds the circle to the model when the mouse is released
     * @param mouseEvent the mouse released event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseReleased(MouseEvent mouseEvent, PaintModel model) {
        if (circle != null) {
            model.addShape(circle);
            System.out.println("Added Circle");
            circle = null;
            circleCenter = null;
            model.changed();
        }
    }

    /**
     * Gets the current circle being created for preview purposes
     * @return the circle being created, or null if no circle being created
     */
    @Override
    public Drawable getPreview() {
        return circle;
    }
}
