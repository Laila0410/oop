package lab2.Problem2;

public class King extends Piece{
	public King(Position a) {
		super(a);
	}
	
	@Override
	public boolean isLegalMove(Position b) {
		return Math.abs(a.x - b.x) <=1 && Math.abs(a.y - b.y) <= 1; 
	}
}
