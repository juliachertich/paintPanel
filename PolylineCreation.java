package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class PolylineCreation implements ShapeCreation {
    private Polyline polyline;

    /**
     * Gets the current polyline
     * @return current Polyline
     */
    public Polyline getPolyline() { return polyline; }


    /**
     * Generates the creation of a new polyline when mouse is pressed
     * @param mouseEvent the mouse press event
     * @param model the PaintModel to update
     */
    @Override
    public void mousePressed(MouseEvent mouseEvent, PaintModel model) {
        Point point = new Point(mouseEvent.getX(), mouseEvent.getY());

        if (polyline == null) {
            polyline = new Polyline();
            model.addShape(polyline);
            polyline.addPoint(point, model.getThickness());
            System.out.println("Started new polyline");
            Color color = model.getColor();
            double thickness = model.getThickness();
            this.polyline.setColor(color);
            this.polyline.setThickness(thickness);
        } else if (mouseEvent.getClickCount() == 2) {  // Double click = finish
            polyline.addPoint(point, model.getThickness());
            polyline = null;
            model.changed();
        } else {  // Single click = add point
            polyline.addPoint(point, model.getThickness());
            model.changed();
        }
    }

    /**
     * Gets the current polyline for preview purposes
     * @return the polyline being created
     */
    @Override
    public Drawable getPreview() {
        return new PolylinePreview(polyline);
    }
}
