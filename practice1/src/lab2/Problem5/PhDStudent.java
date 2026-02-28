package lab2.Problem5;

public class PhDStudent extends Student {

    private String researchField;

    public PhDStudent(String name, int age, String researchField) {
        super(name, age, researchField);
        this.researchField = researchField;
    }

    @Override
    public String getOccupation() {
        return "PhD Student (" + researchField + ")";
    }

    //forbiddens of using my dog
    @Override
    protected boolean canOwn(Animal pet) {
        return !(pet instanceof Dog);
    }
}