package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Handles the creation of a new square using mouse events
 */
public class SquareCreation implements ShapeCreation {
    private Square square;
    private double startX;
    private Double startY;

    /**
     * Generates the creation of a new square when mouse is pressed
     * @param mouseEvent the mouse press event
     * @param model the PaintModel to update
     */
    @Override
    public void mousePressed(MouseEvent mouseEvent, PaintModel model) {
        System.out.println("Started Square");
        Color color = model.getColor();
        double thickness = model.getThickness();
        startX = mouseEvent.getX();
        startY = mouseEvent.getY();
        Point point = new Point(startX, startY);
        this.square = new Square(point, 0, model.getFillStyle(), model.getThickness());
        model.changed();
        this.square.setColor(color);
        this.square.setThickness(thickness);
    }

    /**
     * Updates the squares width and height as the mouse is being dragged
     * @param mouseEvent the mouse drag event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseDragged(MouseEvent mouseEvent, PaintModel model) {
        if(this.square != null) {
            double x, y;
            double currentX = mouseEvent.getX();
            double currentY = mouseEvent.getY();

            double width = currentX - startX;
            double height = currentY - startY;
            double size = Math.max(Math.abs(width), Math.abs(height));

            if (width  < 0) {
                x = startX - size;
            } else {
                x = startX;
            }
            if (height < 0) {
                y = startY - size;
            } else {
                y = startY;
            }

            this.square.setPosition(new Point(x, y));
            this.square.setWidth(size);
            this.square.setHeight(size);
            model.changed();
        }
    }

    /**
     * Finalizes and adds the square to the model when the mouse is released
     * @param mouseEvent the mouse released event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseReleased(MouseEvent mouseEvent, PaintModel model) {
        if(this.square != null) {
            model.addShape(this.square);
            System.out.println("Added Square");
            this.square = null;
            model.changed();
        }
    }


    /**
     * Gets the current square for preview purposes
     * @return the square being created, or null if no rectangle is in progress
     */
    @Override
    public Drawable getPreview() {
        return square;
    }
}
