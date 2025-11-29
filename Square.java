
public class Square extends Shape {
	
	int length;

	public Square(int length) {
		this.length = length;
	}
	
	int calculateArea() {
		area = length * length;
		return area;
	}
}
