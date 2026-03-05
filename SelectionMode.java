package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

/**
 * A mode that allows the user to drag a cursor to select shapes, used for copying, cutting and pasting.
 */
public class SelectionMode {
    private Point selectionStart;
    private Point selectionEnd;
    private boolean isSelecting;
    private PaintModel model;

    /**
     * Create a new SelectionMode with the given model
     * @param model the PaintModel model to update
     */
    public SelectionMode(PaintModel model) {
        this.model = model;

    }

    /**
     * Start the selection rectangle when the mouse is pressed
     * @param mouseEvent the mouse pressed event
     * @param model the PaintModel model to update
     */
    public void mousePressed(MouseEvent mouseEvent, PaintModel model) {
        selectionStart = new Point(mouseEvent.getX(), mouseEvent.getY());
        isSelecting = true;
        model.clearSelectedDrawables();

    }

    /**
     * Update the selection rectangle as the mouse is dragged
     * @param mouseEvent the mouse dragged event
     * @param model the PaintModel to update
     */
    public void mouseDragged(MouseEvent mouseEvent, PaintModel model) {
        if (isSelecting) {
            selectionEnd = new Point(mouseEvent.getX(), mouseEvent.getY());
            model.changed();
        }
    }

    /**
     *
     * @param mouseEvent the mouse released event
     * @param model the PaintModel to update
     */
    public void mouseReleased(MouseEvent mouseEvent, PaintModel model) {
        if (isSelecting && selectionStart != null && selectionEnd != null) {
            double x = Math.min(selectionStart.getX(), selectionEnd.getX());
            double y = Math.min(selectionStart.getY(), selectionEnd.getY());
            double width = Math.abs(selectionEnd.getX() - selectionStart.getX());
            double height = Math.abs(selectionEnd.getY() - selectionStart.getY());
            selectDrawablesInRectangle(x, y, width, height);


        }
        isSelecting = false;
        selectionStart = null;
        selectionEnd = null;
        model.changed();



    }

    /**
     * Complete the selection rectangle and select all shapes within it when mouse is released
     * Gets the point where the selection started
     * @return Point representing the selection start
     */
    public Point getSelectionStart() {
        return  selectionStart;
    }

    /**
     * Gets the point where the selection ends
     * @return Point representing the selection end
     */
    public Point getSelectionEnd() {
        return  selectionEnd;
    }

    /**
     * Gets whether the current mode is selecting
     * @return true if select mode, false otherwise
     */
    public boolean isSelecting() {
        return isSelecting;
    }

    /**
     * Selects all shapes that are in the bounds of the selection rectangle
     *
     * @param x the x coordinate of the selection rectangle
     * @param y the y coordinate of the selection rectangle
     * @param width the width of the selection rectangle
     * @param height the height of the selection rectangle
     */
    public void selectDrawablesInRectangle(double x, double y, double width, double height) {
        model.clearSelectedDrawables();
        // Check all the shapes in the bounds
        for (Drawable d : model.getDrawables()) {
            if (d instanceof Shape) {
                Shape s = (Shape) d;
                double sx = s.getX();
                double sy = s.getY();
                if (sx >= x && sx <= x + width && sy >= y && sy <= y + height) {
                    model.selectDrawable(d);
                }
            } else if (d.getClass() == Polyline.class) {
                // Check if any point of the polyline is in the rectangle
                Polyline p = (Polyline) d;
                for (Point pt : p.getPoints()) {
                    if (pt.x >= x && pt.x <= x + width && pt.y >= y && pt.y <= y + height) {
                        model.selectDrawable(d);
                        break;
                    }
                }
            } else if (d.getClass() == Squiggle.class) {
                Squiggle sq = (Squiggle) d;
                for (Point pt : sq.getPoints()) {
                    if (pt.x >= x && pt.x <= x + width && pt.y >= y && pt.y <= y + height) {
                        model.selectDrawable(d);
                        break;
                    }
                }
            }
        }
    }
}
