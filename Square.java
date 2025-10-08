package org.example;
public class Square extends Rectangle {
    public Square(Point centerPoint, double side) {
        super(centerPoint, side, side);
    }

    @Override
    public String getDetail() {
        return "Square - side: " + width + ", center: " + centerPoint;
    }
}

