package com.example.restservice.domain;

public class Rectangle implements IShape {
    private Point2D origin = new Point2D(0,0);
    private double ancho;
    private double alto;

    public Rectangle() { }

    public Point2D getOrigin() { return origin; }
    public void setOrigin(Point2D origin) { this.origin = origin; }

    public double getAncho() { return ancho; }
    public void setAncho(double ancho) {
        if (ancho <= 0) throw new IllegalArgumentException("ancho must be > 0");
        this.ancho = ancho;
    }

    public double getAlto() { return alto; }
    public void setAlto(double alto) {
        if (alto <= 0) throw new IllegalArgumentException("alto must be > 0");
        this.alto = alto;
    }

    @Override public String nombre() { return "Rectángulo"; }
    @Override public double area() { return ancho * alto; }
    @Override public double perimetro() { return 2 * (ancho + alto); }
}
