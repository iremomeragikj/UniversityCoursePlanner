public class Course {
    private String code;
    private String name;
    private int credits;

    //Constructor
    public Course(String code, String name, int credits){
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be positive.");
        }
        this.code = code.trim().toUpperCase();
        this.name = name.trim();
        this.credits = credits;
    }

    //Getters
    public String getCode(){
        return code;
    }
    public String getName(){
        return name;
    }
    public int getCredits(){
        return credits;
    }

    //Course information
    @Override
    public String toString(){
        return code + " - " + name + " (" + credits + " credits)";
    }
}
