package com.in28minutes.firstjavaproject;


public class Rectangle {
    private static final int DEFAULT_SIZE = 10;
    
    private int length;
    private int width;
    
    public Rectangle() {
        this.length = DEFAULT_SIZE;
        this.width = DEFAULT_SIZE;
    }
    
    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }
    
    public void setLength(int length) {
        this.length = length;
    }
    
    public void setWidth(int width) {
        this.width = width;
    }
    
    public void setLength_Width(int length, int width) {
        this.length = length;
        this.width = width;
    }
    
    public int getLength() {
        return this.length;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int findArea() {
        return this.length * this.width;
    }
    
    public int findPerimeter() {
        return 2 * (this.length + this.width);
    }
    
    @Override
	public String toString() {
        return "Rectangle[length=" + length + ", width=" + width + "]";
    }
    
	@Override
	public boolean equals(Object obj) {
        if (this == obj) {
			return true;
		}
        if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
        
        Rectangle rectangle = (Rectangle) obj;
        return length == rectangle.length && width == rectangle.width;
    }
}
