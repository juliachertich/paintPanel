package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Handles the creation of a new triangle using mouse events
 */
public class TriangleCreation implements ShapeCreation{
    private Point triangleStart = null;
    private Triangle triangle = null;

    /**
     * Gets the current triangle
     * @return the current triangle
     */
    public Triangle getTriangle(){ return triangle; }

    /**
     * Generates the creation of a new triangle when mouse is pressed
     * @param e the mouse press event
     * @param model the PaintModel to update
     */
    @Override
    public void mousePressed(MouseEvent e, PaintModel model) {
        System.out.println("Started Triangle");
        Color color = model.getColor();
        triangleStart = new Point(e.getX(), e.getY());
        triangle = new Triangle(triangleStart, triangleStart, triangleStart, model.getFillStyle(), model.getThickness());
        model.changed();
        this.triangle.setColor(color);
    }

    /**
     * Updates the triangle as the mouse is being dragged
     * @param mouseEvent the mouse drag event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseDragged(MouseEvent mouseEvent, PaintModel model) {
        if (triangleStart == null || triangle == null) return;

        double x1 = triangleStart.x;
        double y1 = triangleStart.y;
        double x2 = mouseEvent.getX();
        double y2 = mouseEvent.getY();

        double minX = Math.min(x1, x2);
        double maxX = Math.max(x1, x2);
        double minY = Math.min(y1, y2);
        double maxY = Math.max(y1, y2);

        Point leftBase = new Point(minX, maxY);
        Point rightBase = new Point(maxX, maxY);
        Point top = new Point((minX + maxX)/2.0, minY);

        triangle.setPoint1(leftBase);
        triangle.setPoint2(rightBase);
        triangle.setPoint3(top);

        model.changed();
    }

    /**
     * Finalizes and adds the triangle to the model when the mouse is released
     * @param mouseEvent the mouse released event
     * @param model the PaintModel to update
     */
    @Override
    public void mouseReleased(MouseEvent mouseEvent, PaintModel model) {
        if (triangle != null) {
            Triangle fTriangle = new Triangle(triangle.getPoint1(), triangle.getPoint2(), triangle.getPoint3(),
                    model.getFillStyle(), model.getThickness());
            fTriangle.setColor(triangle.getColor());
            model.addShape(fTriangle);
        }
        triangleStart = null;
        triangle = null;
        System.out.println("Added Triangle");

        model.changed();
    }

    /**
     * Gets the current triangle for preview purposes
     * @return the squiggle being created, or null if no rectangle is in progress
     */
    @Override
    public Drawable getPreview() {
        return triangle;
    }
}
