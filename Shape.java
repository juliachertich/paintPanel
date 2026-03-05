package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;
import java.util.Observable;

/**
 * Base class representing a generic shape in the paint application.
 * This shape class extends Observable to support Observer pattern, allowing
 * shapes to notify observers when their properties change.
 *
 */
public class Shape extends Observable{
    protected String fillStyle;
    protected double thickness;
    private double x,y;
    private Color color;

    /**
     * Constructs a new Shape with the specified position and fill style.
     *
     * @param x the x-coordinate of the shape's position
     * @param y the y-coordinate of the shape's position
     * @param fillStyle the fill style of the shape (e.g., "Solid" or "Outline")
     */
    public Shape(double x, double y, String fillStyle, double thickness) {
        this.fillStyle = fillStyle;
        this.thickness = thickness;
        setPosition(x,y);
    }

    /**
     * Sets the line thickness for this shape.
     *
     * @param level the new thickness
     */
    public void setThickness(double level) { this.thickness = level; }

    /**
     * Returns the thickness used to draw this shape.
     *
     * @return the thickness value
     */
    public double getThickness() { return this.thickness; }

    /**
     * Sets the fill style of the shape and notifies observers of the change.
     *
     * @param style the new fill style for the shape
     */
    public void setFillStyle(String style) {
        this.fillStyle = style;
        setChanged();
        notifyObservers();
    }

    /**
     * Gets the current fill style of the shape.
     *
     * @return the fill style of the shape
     */
    public String getFillStyle() {
        return this.fillStyle;
    }

    /**
     * Sets the position of the shape and notifies observers of the change.
     *
     * @param x the new x-coordinate
     * @param y the new y-coordinate
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
        this.setChanged();
        this.notifyObservers();
    }

    /**
     * Sets the x-coordinate of the shape's position.
     *
     * @param x the new x-coordinate
     */
    public void setX(double x) {
        setPosition(x,y);
    }

    /**
     * Sets the y-coordinate of the shape's position.
     *
     * @param y the new x-coordinate
     */
    public void setY(double y) {
        setPosition(x,y);
    }

    /**
     * Gets the x-coordinate of the shape's position.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the shape's position.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the color of the shape.
     *
     * @return the color of the shape
     */
    public Color getColor() { return color; }

    /**
     * Sets the color of the shape.
     *
     * @param color the colour of the shape
     */
    public void setColor(Color color) {
        this.color = color;
        setChanged();
        notifyObservers();
    }
}
