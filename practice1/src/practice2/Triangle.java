package practice2;

public class Triangle {
private int width;
		public Triangle(int width) {
			this.width = width;																
		}
		public String toString() {
			StringBuilder sb = new StringBuilder();
			for(int i = 1; i <= i; i++) {
				for(int j = 1; j <= width; j++) {
					sb.append("[*]");
				}
				sb.append("\n");
			}
			return sb.toString();
		}
		public static void main(String[] args) {
			Triangle t = new Triangle(3);
			System.out.println(t.toString());
		}
}
