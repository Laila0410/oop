package lab2.Problem1.PartB;

public abstract class LibraryItem {
	protected String title;
	protected String author;
	protected int publicanYear;
	
	public LibraryItem(String title, String author, int year) {
		this.title = title;
		this.author = author;
		this.publicanYear = year;
	}
	public String getTitle() {return title;}
	public String getAuthor() {return author;}
	public int getPublicanYear() {return publicanYear;}
	@Override 
	public String toString() {
		return title + " by" + author + "( " + publicanYear + " )";
	}
}