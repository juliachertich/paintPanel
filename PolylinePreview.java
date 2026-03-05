package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.io.Serializable;
import java.util.ArrayList;

public class PolylinePreview implements Drawable {
    private final Polyline poly;


    /**
     * Sets the current polyline
     * @param poly Polyline to set as preview
     */
    public PolylinePreview(Polyline poly) { this.poly = poly; }

    /**
     * draws the polyline on the canvas
     * @param g2d the GraphicsContext to draw on
     */
    @Override
    public void draw(GraphicsContext g2d) {
        Color color;
        if (poly != null) {
            if (poly.getColor() != null) {
                color = poly.getColor();
            } else {
                color = Color.BLACK;
            }
            g2d.setStroke(color);

            ArrayList<Point> ps = poly.getPoints();
            for (int i = 0; i < ps.size() - 1; i++) {
                Point p1 = ps.get(i), p2 = ps.get(i + 1);
                g2d.setLineWidth(poly.getThickness());
                g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }

            for (Point p : ps) {
                g2d.fillOval(p.x - 3, p.y - 3, 6, 6);
            }
        }
    }
}
