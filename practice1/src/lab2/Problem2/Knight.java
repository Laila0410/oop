package lab2.Problem2;

public class Knight extends Piece{
	public Knight(Position a) {
		super(a);
	}
	@Override
	public boolean isLegalMove(Position b) {
		int dy = Math.abs(a.x - b.x);
		int dx = Math.abs(a.y - b.y);

		return (dy == 2 && dx ==1) || (dy == 1 && dx == 2);
	}
}
