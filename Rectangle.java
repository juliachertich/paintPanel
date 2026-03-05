package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Represents a rectangle shape that can be drawn on a canvas.
 * A rectangle is defined by a point (top-left corner), width, and height.
 * It extends the Shape class and implements the Drawable interface.
 *
 */

 public class Rectangle extends Shape implements Drawable{
    private Point point;
    private double width;
    private double height;
    private double x;
    private double y;

    /**
     * Constructs a new Rectangle with specified parameters
     * @param point top left corner of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     * @param fillStyle fill style of the rectangle
     */
    public Rectangle(Point point, double width, double height, String fillStyle, double thickness) {
        super(0,0, fillStyle, thickness);
        this.point = point;
        this.width = width;
        this.height = height;

    }

    /**
     * Gets the top left corner of the rectangle
     * @return the point representing the top left corner of the rectangle
     */
    public Point getPoint() {
        return this.point;
    }

    /**
     * Sets the top left corner of the rectangle
     * @param point Point representing the top left corner of the rectangle
     */
    public void setPoint(Point point) {
        this.point = point;
        setChanged();
        notifyObservers();
    }

    /**
     * Sets the position of the rectangle using a Point object.
     * @param point point the point containing x and y coordinates
     */
    public void setPosition(Point point) {
        setPosition(point.x,point.y);
        setChanged();
        notifyObservers();
    }

    /**
     * Sets the width of the rectangle and notifies observers of the change.
     *
     * @param width the new width of the rectangle
     */
    public void setWidth(double width) {
        this.width = width;
        setChanged();
        notifyObservers();
    }

    /**
     * Gets the width of the rectangle.
     *
     * @return the width of the rectangle
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Sets the height of the rectangle and notifies observers of the change.
     *
     * @param height the new width of the rectangle
     */
    public void setHeight(double height) {
        this.height = height;
        setChanged();
        notifyObservers();
    }

    /**
     * Gets the height of the rectangle.
     *
     * @return the height of the rectangle
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * Draws the rectangle on the canvas
     * If the fill style is "Solid", the rectangle is filled with color.
     * Otherwise, only the outline is drawn.
     *
     * @param g2d the GraphicsContext on which to draw the rectangle
     */
    @Override
    public void draw(GraphicsContext g2d) {
        double x = getX();
        double y = getY();
        double w = getWidth();
        double h = getHeight();

        if (getFillStyle().equals("Solid")) {
            g2d.setFill(getColor());
            g2d.fillRect(x, y, w, h);
        } else {
            g2d.setLineWidth(getThickness());
            g2d.setStroke(getColor());
            g2d.strokeRect(x, y, w, h);
        }
    }
}
