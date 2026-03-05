package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Oval a type of shape with seperated horizontal and vertical radii
 */
public class Oval extends Shape implements Drawable {
    private Point centre;
    private double radiusX;
    private double radiusY;

    /**
     * Create a new oval object
     * @param centre the centre of the oval
     * @param radius1 the X radius
     * @param radius2 the Y radius
     * @param fillStyle specified fill style
     */
    public Oval(Point centre, double radius1, double radius2, String fillStyle,  double thickness) {
        super(centre.x, centre.y, fillStyle, thickness);
        setRadiusX(radius1);
        setRadiusY(radius2);
        setCentre(centre);
    }

    /**
     * returns the centre of the oval
     * @return Point representing the centre
     */
    public Point getCentre() {
        return new Point(getX(), getY());
    }

    /**
     * Sets a specified point for the centre
     * @param centre a new specified point for the centre
     */
    public void setCentre(Point centre) {
        setPosition(centre.x, centre.y);
        setChanged();
        notifyObservers();
    }

    /**
     * returns the X radius
     * @return the X radius
     */
    public double getRadiusX() {
        return radiusX;
    }

    /**
     * sets the new X radius and notifies the observers
     * @param radiusX the new X radius
     */

    public void setRadiusX(double radiusX) {
        this.radiusX = radiusX;
        setChanged();
        notifyObservers();
    }

    /**
     * sets the new Y radius and notifies the observers
     * @param radiusY the new X radius
     */
    public void setRadiusY(double radiusY) {
        this.radiusY = radiusY;
        setChanged();
        notifyObservers();
    }


    /**
     * returns the Y radius
     * @return the Y radius
     */
    public double getRadiusY() {
        return radiusY;
    }

    /**
     * draws the oval on the canvas
     * @param g2d the GraphicsContext to draw on
     */
    @Override
    public void draw(GraphicsContext g2d) {
        double x = getCentre().x - getRadiusX();
        double y = getCentre().y - getRadiusY();
        double radius1 = getRadiusX() * 2;
        double radius2 = getRadiusY() * 2;

        if (getFillStyle().equals("Solid")) {
            g2d.setFill(getColor());
            g2d.fillOval(x, y, radius1, radius2);
        } else {
            g2d.setStroke(getColor());
            g2d.setLineWidth(getThickness());
            g2d.strokeOval(x, y, radius1, radius2);
        }
    }
}
