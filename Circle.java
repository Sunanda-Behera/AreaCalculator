
public class Circle extends Shape2{
	double radius;

	public Circle(double radius) {
		this.radius = radius;
	}
	double calculateArea() {
		area = Math.PI * radius * radius;
		return area;
	}
}
