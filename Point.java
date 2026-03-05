package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

public class Point {
    double x, y; // Available to our package
    private Color color;

    Point(double x, double y){
            this.x=x; this.y=y;
    }

    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }

    public Color getColor() { return color; }

    public void setColor(Color color) { this.color = color; }
}
