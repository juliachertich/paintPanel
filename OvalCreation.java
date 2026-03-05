package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Handles the creation of an oval using mouse events
 */
public class OvalCreation implements ShapeCreation {
    private Point ovalCenter;
    private Oval oval;

    /**
     * Initializes the creation of a new oval when mouse is pressed
     * @param mouseEvent the mouse press event
     * @param model the PaintModel to update
     */
    @Override
    public void mousePressed(MouseEvent mouseEvent, PaintModel model) {
        System.out.println("Started Oval");
        Color color = model.getColor();
        double thickness = model.getThickness();
        ovalCenter = new Point(mouseEvent.getX(), mouseEvent.getY());
        oval = new Oval(ovalCenter, 0, 0, model.getFillStyle(), model.getThickness()); // starting radius is 0
        model.changed();
        this.oval.setColor(color);
        this.oval.setThickness(thickness);
    }

    /**
     * Updates the oval's radii as the mouse is being dragged
     * @param mouseEvent the mouse drag event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseDragged(MouseEvent mouseEvent, PaintModel model) {
        if (oval != null) {
            double dx = mouseEvent.getX() - ovalCenter.x;
            double dy = mouseEvent.getY() - ovalCenter.y;
            double radiusX = Math.abs(dx);
            double radiusY = Math.abs(dy);

            oval.setRadiusX(radiusX);
            oval.setRadiusY(radiusY);
            model.changed();
        }
    }

    /**
     * Creates preview of oval at the cursor position
     * @param mouseEvent the mouse move event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseMoved(MouseEvent mouseEvent, PaintModel model) {
        Point point = new Point(mouseEvent.getX(), mouseEvent.getY());
        oval =  new Oval(point, 0, 0, model.getFillStyle(), model.getThickness());
        model.changed();
    }

    /**
     * Finalizes and adds the oval to the model when the mouse is released
     * @param mouseEvent the mouse released event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseReleased(MouseEvent mouseEvent, PaintModel model) {
        if (oval != null) {
            model.addShape(oval);
            System.out.println("Added Oval");
            oval = null;
        }
        model.changed();
    }

    /**
     * Gets the current oval for preview purposes
     * @return the oval being created, or null if no oval is in progress
     */
    @Override
    public Drawable getPreview() {
        return oval;
    }
}
