package ca.utoronto.utm.assignment2.paint;
import javafx.scene.canvas.Canvas;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Observable;
import java.util.Observer;

public class PaintPanel extends Canvas implements EventHandler<MouseEvent>, Observer {
    private final PaintModel model;
    private ShapeCreation currentShape;

    private String currentFillStyle = "Solid";
    private double currentThicknessLevel = 1.0;

    private boolean isSelecting = false;
    private String currentMode = "draw";
    private SelectionMode selectionMode;

    public PaintPanel(PaintModel model) {
        super(300, 300);
        this.model=model;
        this.model.addObserver(this);
        this.selectionMode = new SelectionMode(model);

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.addEventHandler(MouseEvent.MOUSE_MOVED, this);
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);

        this.setMode(new CircleCreation());
    }
    /**
     *  Controller aspect of this
     */
    public void setMode(ShapeCreation shape){
        this.currentShape = shape;
    }


    public void setSelectionMode(boolean selecting) {
        if (selecting) {
            currentMode = "select";
        } else {
            currentMode = "draw";
        }
    }

    /**
     * Set the current fill style
     *
     * @param style {solid, outline}
     */
    public void setCurrentFillStyle(String style) {
        this.currentFillStyle = style;
        System.out.println(this.currentFillStyle);
        if (this.currentShape != null) {
            this.currentShape.setFillStyle(style);
        }
    }

    /**
     * Sets the thickness level and applies it to the current shape tool.
     *
     * @param level the selected thickness level
     */
    public void setThickness(double level) {
        this.currentThicknessLevel = level;
        if (currentShape != null) {
            currentShape.setThickness(level);
        }
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        if (currentMode.equals("select")) {
            // Use selection mode handlers
            switch (mouseEvent.getEventType().getName()) {
                case "MOUSE_PRESSED":
                    selectionMode.mousePressed(mouseEvent, model);
                    break;
                case "MOUSE_DRAGGED":
                    selectionMode.mouseDragged(mouseEvent, model);
                    break;
                case "MOUSE_RELEASED":
                    selectionMode.mouseReleased(mouseEvent, model);
                    break;
                default:
                    break;
            }
        } else if (currentShape != null) {
            // Use shape creation handlers (original code)
            switch (mouseEvent.getEventType().getName()) {
                case "MOUSE_PRESSED":
                    currentShape.mousePressed(mouseEvent, model);
                    break;
                case "MOUSE_DRAGGED":
                    currentShape.mouseDragged(mouseEvent, model);
                    break;
                case "MOUSE_RELEASED":
                    currentShape.mouseReleased(mouseEvent, model);
                    break;
                case "MOUSE_MOVED":
                    currentShape.mouseMoved(mouseEvent, model);
                    break;
                default:
                    break;
            }
        }
    }
    @Override
    public void update(Observable o, Object arg) {

        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());

        for (Drawable d : model.getDrawables()) {
            d.draw(g2d);
        }

        if (currentShape != null) {
            Drawable preview = currentShape.getPreview();
            if (preview != null) preview.draw(g2d);
        }

        // Draw selection rectangle while dragging
        Point selectionStart = selectionMode.getSelectionStart();
        Point selectionEnd = selectionMode.getSelectionEnd();

        if (selectionMode.isSelecting() && selectionStart != null && selectionEnd != null){
            double x = Math.min(selectionStart.getX(), selectionEnd.getX());
            double y = Math.min(selectionStart.getY(), selectionEnd.getY());
            double width = Math.abs(selectionEnd.getX() - selectionStart.getX());
            double height = Math.abs(selectionEnd.getY() - selectionStart.getY());

            g2d.setFill(Color.rgb(0, 120, 215, 0.2));
            g2d.fillRect(x, y, width, height);
            g2d.setStroke(Color.BLUE);
            g2d.strokeRect(x, y, width, height);

        }
    }
}
