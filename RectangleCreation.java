package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Handles the creation of a rectangle using mouse events
 */
public class RectangleCreation implements ShapeCreation{
    private Rectangle rectangle;

    /**
     * Gets the current rectangle
     * @return current rectangle
     */
    public Rectangle getRectangle() { return rectangle; }

    /**
     * Generates the creation of a new rectangle when mouse is pressed
     * @param mouseEvent the mouse press event
     * @param model the PaintModel to update
     */
    @Override
    public void mousePressed(MouseEvent mouseEvent, PaintModel model) {
        System.out.println("Started Rectangle");
        Color color = model.getColor();
        double thickness = model.getThickness();
        Point point = new Point(mouseEvent.getX(), mouseEvent.getY());
        rectangle = new Rectangle(point, 0, 0, model.getFillStyle(), model.getThickness()); // starting size is (0, 0)
        model.changed();
        this.rectangle.setColor(color);
        this.rectangle.setThickness(thickness);
    }

    /**
     * Updates the rectangles width and height as the mouse is being dragged
     * @param mouseEvent the mouse drag event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseDragged(MouseEvent mouseEvent, PaintModel model) {
        if (rectangle != null) {
            double newX = mouseEvent.getX();
            double newY = mouseEvent.getY();
            double startX = this.rectangle.getPoint().x;
            double startY = this.rectangle.getPoint().y;

            double minX = Math.min(newX, startX);
            double minY = Math.min(newY, startY);

            this.rectangle.setPosition(new Point(minX, minY));
            double width = Math.abs(newX - startX);
            double height = Math.abs(newY - startY);

            this.rectangle.setWidth(width);
            this.rectangle.setHeight(height);
            model.changed();
        }
    }

    /**
     * Creates preview of rectangle at the cursor position
     * @param mouseEvent the mouse move event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseMoved(MouseEvent mouseEvent, PaintModel model) {
        Point point = new Point(mouseEvent.getX(), mouseEvent.getY());
        rectangle = new Rectangle(point, 0, 0, model.getFillStyle(), model.getThickness());
        model.changed();
    }


    /**
     * Finalizes and adds the rectangle to the model when the mouse is released
     * @param mouseEvent the mouse released event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseReleased(MouseEvent mouseEvent, PaintModel model) {
        if (rectangle != null) {
            model.addShape(rectangle);
            System.out.println("Added Rectangle");
            rectangle = null;
            model.changed();
        }
    }

    /**
     * Gets the current rectangle for preview purposes
     * @return the rectangle being created, or null if no rectangle is in progress
     */
    @Override
    public Drawable getPreview() {
        return rectangle;
    }
}

