package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.Observable;


public class Polyline extends Observable implements Drawable {
    private ArrayList<Point> points = new ArrayList<>();
    private Color color;
    private double thickness;

    /**
     * Add a point to the polyline and notify the observers
     * @param p Point added to the polyline
     */
    public void addPoint(Point p, double thickness){
        this.thickness = thickness;
        this.points.add(p);
        this.setChanged();
        this.notifyObservers();
    }

    /**
     * returns an ArrayList of points
     * @return ArrayList of Points for the polyline
     */
    public ArrayList<Point> getPoints(){
        return points;
    }

    /**
     * gets the colour of the polyline
     * @return Colour of the polyline
     */
    public Color getColor() { return color; }

    /**
     * Sets the polyline to a specified colour and notifies the user
     * @param color Colour to change the polyline
     */
    public void setColor(Color color) {
        this.color = color;
        this.setChanged();
        this.notifyObservers();
    }
    /**
     * Returns the thickness used for drawing this polyline.
     *
     * @return the thickness value
     */
    public double getThickness() { return this.thickness; }

    /**
     * Sets the thickness for this polyline.
     *
     * @param level the thickness the user picked
     */
    public void setThickness(double level) { this.thickness = level; }

    /**
     * draws the polyline on the canvas
     * @param g2d the GraphicsContext to draw on
     */
    @Override
    public void draw(GraphicsContext g2d) {
        g2d.setStroke(getColor());
        g2d.setFill(getColor());
        ArrayList<Point> polyPoint = getPoints();
        for (int i = 0; i < polyPoint.size() - 1; i++) {
            Point p1 = polyPoint.get(i);
            Point p2 = polyPoint.get(i + 1);
            g2d.setLineWidth(getThickness());
            g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }


}
