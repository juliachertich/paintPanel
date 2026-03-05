package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Triangle that extends Shape. A triangle has three different points.
 * This class provides methods to set and get the three different points of the triangle, as well as the method to
 * draw the triangle on the canvas
 */
public class Triangle extends Shape implements Drawable {
    private Point point1,  point2, point3;

    public Triangle(Point point1, Point point2, Point point3, String fillStyle, double thickness) {
        super(point1.x, point1.y, fillStyle, thickness);
        this.point2 = point2;
        this.point3 = point3;
    }

    /**
     * gets point1 of the triangle
     * @return Point1 of the triangle
     */
    public Point getPoint1() { return new Point(getX(), getY());}

    /**
     * gets point2 of the triangle
     * @return Point2 of the triangle
     */
    public Point getPoint2() { return point2; }

    /**
     * gets the point3 of the squiggle line
     * @return Point3 of the squiggle line
     */
    public Point getPoint3() { return point3; }

    /**
     * Set point1 for triangle and notify the observer
     * @param point1 Point locating at the left of the base
     */
    public void setPoint1(Point point1) {
        setPosition(point1.x, point1.y);
        setChanged();
        notifyObservers();
    }

    /**
     * Set point2 for triangle and notify the observer
     * @param point2 Point locating at the right of the base
     */
    public void setPoint2(Point point2) {
        this.point2 = point2;
        setChanged();
        notifyObservers();
    }

    /**
     * Set point3 for triangle and notify the observer
     * @param point3 Point locating at the top
     */
    public void setPoint3(Point point3) {
        this.point3 = point3;
        setChanged();
        notifyObservers();
    }

    /**
     * draws the triangle on the canvas
     * @param g2d the GraphicsContext to draw on
     */
    @Override
    public void draw(GraphicsContext g2d) {
        g2d.setFill(getColor());
        double[] x = {getPoint1().x, getPoint2().x, getPoint3().x};
        double[] y = {getPoint1().y, getPoint2().y, getPoint3().y};

        if (getFillStyle().equals("Solid")) {
            g2d.setFill(getColor());
            g2d.fillPolygon(x, y, 3);
        } else {
            g2d.setLineWidth(getThickness());
            g2d.setStroke(getColor());
            g2d.strokePolygon(x, y, 3);
        }
    }
}
