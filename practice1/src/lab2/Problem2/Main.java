package lab2.Problem2;

public class Main {

	public static void main(String[] args) {
		Piece rook = new Rook(new Position(1, 1));
		System.out.println("Rook move: " + rook.isLegalMove(new Position(1, 8)));
		Piece bishop = new Bishop(new Position(3, 3));
		System.out.println("Bishop move: " + bishop.isLegalMove(new Position(6, 6)));
		Piece king = new King(new Position(4, 4));
		System.out.println("King move: " + king.isLegalMove(new Position(6, 6)));
		Piece knight = new Knight(new Position(4,4));
		System.out.println("Knight move: " + knight.isLegalMove(new Position(5, 6)));
		Piece pawn = new Pawn(new Position(2, 2));
		System.out.println("Pawn move: " + pawn.isLegalMove(new Position(4, 4)));
	}

}
