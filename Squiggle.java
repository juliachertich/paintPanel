package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Observable;

public class Squiggle extends Observable implements Drawable {
    private final ArrayList<Point> points = new ArrayList<>();
    private Color color;
    private double thickness;

    /**
     * Add a point to the squiggle
     * @param p Point added to the squiggle
     */
    public void addPoint(Point p) {
        points.add(p);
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
     * gets the color of the squiggle line
     * @return Color of the squiggle line
     */
    public Color getColor() { return color; }

    /**
     * Set color for squiggle and notify the observer
     * @param color Color that is intended to be set for squiggle
     */
    public void setColor(Color color) {
        this.color = color;
        setChanged();
        notifyObservers();
    }

    /**
     * gets an ArrayList of Point objects and return
     * @return ArrayList of Point objects for squiggle
     */
    public ArrayList<Point> getPoints() {
        return points;
    }

    /**
     * draws the squiggle on the canvas
     * @param g2d the GraphicsContext to draw on
     */
    @Override
    public void draw(GraphicsContext g2d) {
        g2d.setStroke(getColor());
        if (points.size() < 2) return;

        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            g2d.setLineWidth(getThickness());
            g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
}
