package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Square extends Rectangle implements Drawable {

    public Square(Point point, double width, String fillStyle, double thickness) {
        super(point, width, width, fillStyle, thickness);
    }

    @Override
    public void setHeight(double h) {
        double size = Math.abs(h);
        super.setHeight(size);
        super.setWidth(size);
    }

    @Override
    public void setWidth(double w) {
        double size = Math.abs(w);
        super.setHeight(size);
        super.setWidth(size);
    }

    @Override
    public void draw(GraphicsContext g2d) {
        double x = getX();
        double y = getY();
        double w = getWidth();

        if (getFillStyle().equals("Solid")) {
            g2d.setFill(getColor());
            g2d.fillRect(x, y, w, w);
        } else {
            g2d.setLineWidth(getThickness());
            g2d.setStroke(getColor());
            g2d.strokeRect(x, y, w, w);
        }
    }
}
