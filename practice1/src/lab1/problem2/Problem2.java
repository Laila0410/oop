package lab1.problem2;

public class Problem2 {

    enum Years {
        FRESHMAN("Freshman"),
        SOPHOMORE("Sophomore"),
        JUNIOR("Junior"),
        SENIOR("Senior");

        private final String label;

        Years(String label) {         
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    public static final String UNI = "KBTU";

    public static int studentCount = 0;

    private final String id;

    private Years year;

    {
        studentCount++;
    }

    public Problem2(Years year, String id) {  
        this.year = year;
        this.id = id;
    }

    public void printInfo() {
        System.out.println("Year: " + year.getLabel());
    }

    public void printInfo(boolean showId) {
        if (showId) {
            System.out.println("Year: " + year.getLabel() + ", ID: " + id);
        } else {
            printInfo();
        }
    }
    public String getId() {
        return id;
    }

    public Years getYear() {
        return year;
    }

    public void setYear(Years year) {
        this.year = year;
    }

    
}
