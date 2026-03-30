package lab2.Problem2;

public class Queen extends Piece{
	public Queen(Position a) {
		super(a);
	}	
	
	@Override
	public boolean isLegalMove(Position b) {
		return Math.abs(a.x - b.x) == Math.abs(a.y - b.y) ||
				(a.x == b.x || a.y == b.y); 
	}
}
