package com.example.restservice.web.dto;

public class CreateShapeResponse {
    private final String name;
    private final double area;
    private final double perimeter;

    public CreateShapeResponse(String name, double area, double perimeter) {
        this.name = name; this.area = area; this.perimeter = perimeter;
    }

    public String getName() { return name; }
    public double getArea() { return area; }
    public double getPerimeter() { return perimeter; }
}
