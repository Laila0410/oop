/*
package lab1.problem4;

public class Course {
    private final String name;
    private final String description;
    private final int credits;

    public Course(String name, String description, int credits) {
        this.name = name;
        this.description = description;
        this.credits = credits;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getCredits() { return credits; }

    @Override
    public String toString() {
        return name + " " + description + " (" + credits + " credits)";
    }
}
 */
package lab1.problem4;
public class Course{
	private final String name;
	private final String description;
	private final int credits;
	public Course (String name, String description, int credits){
		this.name = name;
		this.description = description;
		this.credits = credits;
	}
	public String getName() {return name;}
	public String description() {return description;}
	public int credits() {return credits;}
	public String toString() {
		return name + " " + description + " (" + credits + "credits)";
	}
}
























