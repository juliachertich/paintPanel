package ca.utoronto.utm.assignment2.paint;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Circle that extends Shape. A circle has a radius and its center point.
 * This class provides methods to set and get the radius and center of
 * a circle.
 */
public class Circle extends Shape implements Drawable {
    private double radius;
    private Point centre;

    /**
     * Create a new circle object
     * @param centre the centre of the circle
     * @param radius the radius of the circle
     * @param fillStyle specified fill style
     */
    public Circle(Point centre, double radius, String fillStyle, double thickness){
                super(centre.x, centre.y, fillStyle, thickness);
                setCentre(centre);
                setRadius(radius);
        }

    /**
     * Set specified point as centre
     * @param centre the centre of the circle
     */
    public void setCentre(Point centre) {
        setPosition(centre.x, centre.y);
    }

    /**
     * Return the center of the circle
     * @return the center of the circle
     */
    public Point getCentre() {
                return new Point(getX(), getY());
        }

    /**
     * Return the radius of the circle
     * @return the radius of the circle
     */
    public double getRadius() {
                return radius;
        }

    /**
     * Set specified radius for circle
     * @param radius the radius of circle
     */
    public void setRadius(double radius) {
        this.radius = radius;
        setChanged();
        notifyObservers();

    }

    @Override
    public void draw(GraphicsContext g2d) {
        double x = getCentre().x - getRadius();
        double y = getCentre().y - getRadius();
        double diameter = getRadius() * 2;
        if (getFillStyle().equals("Solid")) {
            g2d.setFill(getColor());
            g2d.fillOval(x, y, diameter, diameter);
        } else {
            g2d.setStroke(getColor());
            g2d.setLineWidth(getThickness());
            g2d.strokeOval(x, y, diameter, diameter);
        }
    }
}
