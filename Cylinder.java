
public class Cylinder extends Shape2 {
	double height;
	double radius;
	public Cylinder(double height, double radius) {
		this.height = height;
		this.radius = radius;
	}
	double calculateArea() {
		area = 2*Math.PI*radius *(radius + height);
		return area;
	}
	
	
}
