package com.example.restservice.domain;

public class Circle implements IShape {
    private Point2D center = new Point2D(0,0);
    private double radio;

    public Circle() { }

    public Point2D getCenter() { return center; }
    public void setCenter(Point2D center) { this.center = center; }

    public double getRadio() { return radio; }
    public void setRadio(double radio) {
        if (radio <= 0) throw new IllegalArgumentException("radio must be > 0");
        this.radio = radio;
    }

    @Override public String nombre() { return "Círculo"; }
    @Override public double area() { return Math.PI * radio * radio; }
    @Override public double perimetro() { return 2 * Math.PI * radio; }
}
