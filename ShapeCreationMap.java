package ca.utoronto.utm.assignment2.paint;

/**
 * A factory that connects the ShapeChooserPanel with PaintPanel through View, so when a shape is clicked in
 * ShapeChooserPanel, the View gets the String name of the button and can call this class to convert to ShapeCreation
 * variable and set it for PaintPanel
 */
public class ShapeCreationMap {

    /**
     * Matches the String of the pressed button into the corresponding ShapeCreation, return the
     * ShapeCreation variable after instantiation
     *
     * @param name the String name of the pressed button
     * @return the corresponding ShapeCreation class that matches the String name
     */
    public static ShapeCreation create(String name) {
        if (name == null) return null;
        switch (name) {
            case "Circle":
                return new CircleCreation();

            case "Rectangle":
                return new RectangleCreation();

            case "Square":
                return new SquareCreation();

            case "Squiggle":
                return new SquiggleCreation();

            case "Triangle":
                return new TriangleCreation();

            case "Oval":
                return new OvalCreation();

            case "Polyline":
                return new PolylineCreation();

            default:
                return null;
        }
    }
}
