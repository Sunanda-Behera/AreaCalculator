
public class Triangle extends Shape2{
	int height;
	int base;
	public Triangle(int height, int base) {
		this.height = height;
		this.base = base;
	}
	
	double calculateArea() {
		area = 0.5 * height * base;
		return area;
	}

}
