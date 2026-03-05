package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Stack;

/**
 * The PaintModel class manages the state of the paint application including drawables,
 * colors, fill styles, undo/redo functionality, and clipboard operations for cut/copy/paste.
 */
public class PaintModel extends Observable {
    private final ArrayList<Drawable> drawables = new ArrayList<>();
    private Color color = Color.BLACK;
    private ArrayList<Point> points=new ArrayList<Point>();
    private ArrayList<Polyline> polylines = new ArrayList<Polyline>();
    private String fillStyle = "Solid";
    private double thickness = 1.0;

    private final Stack<ArrayList<Drawable>> undoS = new Stack<>();
    private final Stack<ArrayList<Drawable>> redoS = new Stack<>();

    private final ArrayList<Drawable> selectedDrawables = new ArrayList<>();
    private final ArrayList<Drawable> clipboard = new ArrayList<>();

    /**
     * Returns the currently selected line thickness.
     *
     * @return the selected thickness value
     */
    public double getThickness() {
        return thickness;
    }

    /**
     * Updates the global line thickness value used for all newly created shapes.
     *
     * @param level the new thickness selected by the user
     */
    public void setThickness(double level) {
        this.thickness = level;
        System.out.println("Select thickness " + (int) level);
        changed();
    }


    /**
     * Gets the current fill style
     * @return the current fill style as a String (e.g., "Solid" or "Outline")
     */
    public String getFillStyle() {
        return fillStyle;
    }

    /**
     * Sets the current fill style and notifies observers
     * @param style the fill style to set (e.g., "Solid" or "Outline")
     */
    public void setCurrentFillStyle(String style) {
        if (style != null) { this.fillStyle = style; changed(); }
    }

    /**
     * Gets the current drawing color
     * @return the current Color
     */
    public Color getColor() {
        return color;
    }

    /**
     * Sets the current drawing color
     * @param color the current Color
     */
    public void setColor(Color color) {
        this.color = color;
        System.out.println("Selects color " + ColorChooserPanel.colorName(color));
        this.setChanged();
        this.notifyObservers();
    }

    /**
     * Adds a point to the points list and notifies observers
     * @param p the Point to add
     */
    public void addPoint(Point p){
        this.points.add(p);
        changed();
    }

    /**
     * Gets the list of points
     * @return ArrayList of Points
     */
    public ArrayList<Point> getPoints(){
        return points;
    }

    /**
     * add Drawable shape to the model, saves the state and notifies the user
     * @param d Drawable shape to add to the model
     */
    public void addShape(Drawable d) {
        saveState();
        drawables.add(d);
        changed();
    }

    /**
     * Gets the list of all drawable shapes on the canvas
     * @return ArrayList of Drawables
     */
    public ArrayList<Drawable> getDrawables() {
        return drawables;
    }

    /**
     * Marks the model as changed and notifies all observers
     */
    public void changed() {
        setChanged();
        notifyObservers();
    }

    /**
     * Saves the current state of drawables to the undo stack and clears the redo stack
     */
    private void saveState() {
        undoS.push(new ArrayList<>(drawables));
        redoS.clear();
    }

    /**
     * Checks if undo operation is available
     * @return true if there are states in the undo stack, false otherwise
     */
    public boolean canUndo() {
        return !undoS.isEmpty();
    }

    /**
     * Checks if redo operation is available
     * @return true if there are states in the redo stack, false otherwise
     */
    public boolean canRedo() {
        return !redoS.isEmpty();
    }

    /**
     * Undoes the last action by restoring the previous state from the undo stack
     */
    public void undo() {
        if (!canUndo()) return;

        redoS.push(new ArrayList<>(drawables));

        ArrayList<Drawable> previous = undoS.pop();
        drawables.clear();
        drawables.addAll(previous);

        changed();
    }

    /**
     * Redoes the last action by restoring the previous state from the redo stack
     */
    public void redo() {
        if (!canRedo()) return;

        undoS.push(new ArrayList<>(drawables));

        ArrayList<Drawable> next = redoS.pop();
        drawables.clear();
        drawables.addAll(next);

        changed();
    }


    /**
     * Adds a drawable to the selected drawables list if not already selected
     * @param d the Drawable to select
     */
    public void selectDrawable(Drawable d) {
        if (!selectedDrawables.contains(d)) {
            selectedDrawables.add(d);
            changed();
        }
    }

    /**
     * Clears all selected drawables from the selection list
     */
    public void clearSelectedDrawables() {
        selectedDrawables.clear();
        changed();
    }

    /**
     * Copies all currently selected drawables to the clipboard without removing them from the canvas
     */
    public void copy() {
        clipboard.clear();
        for (Drawable d : selectedDrawables) {
            // Create a copy of each selected drawable
            clipboard.add(copyDrawable(d, 0));
        }
    }

    /**
     * Cuts all currently selected drawables by copying them to the clipboard and removing them from the canvas
     */
    public void cut () {
        if (selectedDrawables.isEmpty()) return;
        saveState();
        clipboard.clear();
        for (Drawable d : selectedDrawables) {
            clipboard.add(copyDrawable(d, 0));
        }
        drawables.removeAll(selectedDrawables);
        selectedDrawables.clear();
        changed();
    }

    /**
     * Pastes all the drawables from the clipbaord onto the canvas with 20 pixel offset
     * from their original position
     */
    public void paste () {
        if (clipboard.isEmpty()) return;
        saveState();
        clearSelectedDrawables();
        for (Drawable d : clipboard) {
            Drawable pasted = copyDrawable(d, 20);


            drawables.add(pasted);
            selectedDrawables.add(pasted);
        }
        changed();
    }


    /**
     * Creates a deep copy of a drawable with an optional position offset
     * @param d the Drawable to copy
     * @param offset the pixel offset to apply to the x and y coordinates of the copy
     * @return a new Drawable that is a copy of the original with the specified offset applied
     */
    private Drawable copyDrawable(Drawable d, int offset) {
        if (d.getClass() == Circle.class) {
            Circle c = (Circle) d;
            Circle copy = new Circle(new Point(c.getCentre().x + offset, c.getCentre().y+ offset), c.getRadius(), c.getFillStyle(), c.getThickness());
            copy.setColor(c.getColor());
            return copy;
        }
        if (d.getClass() == Rectangle.class) {
            Rectangle r = (Rectangle) d;
            Rectangle copy = new Rectangle(new Point(r.getPoint().x + offset, r.getPoint().y + offset), r.getWidth(), r.getHeight(), r.getFillStyle(), r.getThickness());
            copy.setX(r.getX() + offset);
            copy.setY(r.getY() + offset);
            copy.setColor(r.getColor());
            return copy;
        }
        if (d.getClass() == Square.class) {
            Square s = (Square) d;
            Square copy = new Square(new Point(s.getPoint().x + offset, s.getPoint().y + offset), s.getWidth(), s.getFillStyle(), s.getThickness());
            copy.setX(s.getX() + offset);
            copy.setY(s.getY() + offset);
            copy.setColor(s.getColor());
            return copy;
        }
        if (d.getClass() == Triangle.class) {
            Triangle t = (Triangle) d;
            Triangle copy = new Triangle(
                    new Point(t.getPoint1().x + offset, t.getPoint1().y + offset),
                    new Point(t.getPoint2().x + offset, t.getPoint2().y + offset),
                    new Point(t.getPoint3().x + offset, t.getPoint3().y + offset),
                    t.getFillStyle(),
                    t.getThickness());
            copy.setColor(t.getColor());
            return copy;

        } if (d.getClass() == Oval.class) {
            Oval o = (Oval) d;
            Oval copy = new Oval(
                    new Point(o.getCentre().x + offset, o.getCentre().y + offset),
                    o.getRadiusX(),
                    o.getRadiusY(),
                    o.getFillStyle(),
                    o.getThickness()
            );
            copy.setColor(o.getColor());
            return copy;
        }
        if  (d.getClass() == Polyline.class) {
            Polyline p = (Polyline) d;
            Polyline copy = new Polyline();
            copy.setColor(p.getColor());
            copy.setThickness(p.getThickness());
            for (Point pt : p.getPoints()) {
                copy.addPoint(new Point(pt.x + offset, pt.y + offset), p.getThickness());
            }
            return copy;
        }
        if (d.getClass() == Squiggle.class) {
            Squiggle s = (Squiggle) d;
            Squiggle copy = new Squiggle();
            copy.setColor(s.getColor());
            copy.setThickness(s.getThickness());
            for (Point pt : s.getPoints()) {
                copy.addPoint(new Point(pt.getX() + offset, pt.getY() + offset));
            }
            return copy;
        }

        return d;
    }

    /**
     * clears the model
     */
    public void clear(){
        this.drawables.clear();
    }
}
