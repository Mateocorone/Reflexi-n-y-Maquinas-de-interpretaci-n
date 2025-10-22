package com.example.restservice.domain;

public class Triangle implements IShape {
    private Point2D a = new Point2D(0,0);
    private Point2D b = new Point2D(1,0);
    private Point2D c = new Point2D(0,1);

    public Triangle() { }

    public Point2D getA() { return a; }
    public void setA(Point2D a) { this.a = a; }
    public Point2D getB() { return b; }
    public void setB(Point2D b) { this.b = b; }
    public Point2D getC() { return c; }
    public void setC(Point2D c) { this.c = c; }

    @Override public String nombre() { return "Triángulo"; }

    @Override
    public double area() {
        return Math.abs(
                a.getX()*(b.getY()-c.getY()) +
                        b.getX()*(c.getY()-a.getY()) +
                        c.getX()*(a.getY()-b.getY())
        ) / 2.0;
    }

    @Override
    public double perimetro() {
        return dist(a,b) + dist(b,c) + dist(c,a);
    }

    private double dist(Point2D p, Point2D q) {
        double dx = p.getX() - q.getX();
        double dy = p.getY() - q.getY();
        return Math.sqrt(dx*dx + dy*dy);
    }
}
