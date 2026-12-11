import java.util.HashSet;
import java.util.Set;
import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.DirectedCycle;
import edu.princeton.cs.algs4.SeparateChainingHashST;

public class CoursePlanner {
    private Course[] courses;
    private int courseCount;
    private Digraph graph;
    private SeparateChainingHashST<String, Integer> courseIndex;

    //Constructor
    public CoursePlanner(int capacity){
        if(capacity <= 0){
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        courses = new Course[capacity];
        courseCount = 0;

        graph =  new Digraph(capacity);

        courseIndex = new SeparateChainingHashST<>();
    }

    //Add a new course
    public void addCourse(Course course){
        if(course == null){
            throw new IllegalArgumentException("Course cannot be null.");
        }
        String code = course.getCode();

        if(courseIndex.contains(code)){
            throw new IllegalArgumentException("Course already exists: " + code);
        }

        if(courseCount >= courses.length){
            throw new IllegalStateException("Course capacity is full.");
        }
        courses[courseCount] = course;
        courseIndex.put(code, courseCount);
        courseCount++;
    }

    // Add a prerequisite relationship
    public void addPrerequisite(String prerequisiteCode, String courseCode){
        Integer prerequisiteIndex = courseIndex.get(prerequisiteCode);
        Integer courseIndexValue = courseIndex.get(courseCode);

        if(prerequisiteIndex == null ||  courseIndexValue == null){
            throw new IllegalArgumentException("One or both courses do not exist.");
        }

        if (prerequisiteIndex.equals(courseIndexValue)) {
            throw new IllegalArgumentException("A course cannot be its own prerequisite.");
        }

        // Check whether this relationship already exists
        for (int neighbor : graph.adj(prerequisiteIndex)) {
            if (neighbor == courseIndexValue) {
                throw new IllegalArgumentException("This prerequisite already exists.");
            }
        }
        // Add the directed edge
        graph.addEdge(prerequisiteIndex, courseIndexValue);
    }

    // Find a course using its code
    public Course findCourse(String code) {
        Integer index = courseIndex.get(code);

        if (index == null) {
            return null;
        }
        return courses[index];
    }

    public Digraph getGraph() {
        return graph;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public Course getCourse(int index) {
        if (index < 0 || index >= courseCount) {
            throw new IndexOutOfBoundsException("Invalid course index.");
        }
        return courses[index];
    }

    // Display all courses
    public void displayCourses() {
        if (courseCount == 0) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("\n--- UNIVERSITY COURSES ---");
        for (int i = 0; i < courseCount; i++) {
            System.out.println(courses[i]);
        }
    }
    // Check whether prerequisite relationships contain a cycle
    public boolean hasCycle() {
        DirectedCycle cycleDetector = new DirectedCycle(graph);
        return cycleDetector.hasCycle();
    }
    public void displayCycle() {
        Digraph activeGraph = getActiveGraph();
        DirectedCycle cycleDetector = new DirectedCycle(activeGraph);
        if (!cycleDetector.hasCycle()) {
            System.out.println("No circular prerequisites found.");
            return;
        }
        System.out.println("\nCircular prerequisites detected!");
        System.out.println("Courses involved:");
        for (int vertex : cycleDetector.cycle()) {
            System.out.println(getCourse(vertex).getCode());
        }
    }

    // Display direct prerequisites of a course
    public void displayPrerequisites(String courseCode) {

        Integer targetIndex = courseIndex.get(
                courseCode.toUpperCase()
        );

        if (targetIndex == null) {
            System.out.println("Course not found: " + courseCode);
            return;
        }

        System.out.println(
                "\nPrerequisites for " + courseCode.toUpperCase() + ":"
        );

        boolean found = false;
        for (int i = 0; i < courseCount; i++) {
            for (int neighbor : graph.adj(i)) {
                if (neighbor == targetIndex) {
                    System.out.println(courses[i].getCode());
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No prerequisites required.");
        }
    }

    // Find courses a student is eligible to take
    public void displayEligibleCourses(Set<String> completedCourses) {

        if (completedCourses == null) {
            throw new IllegalArgumentException(
                    "Completed courses cannot be null."
            );
        }

        // Normalize course codes
        Set<String> completed = new HashSet<>();

        for (String code : completedCourses) {
            if (code != null) {
                completed.add(code.trim().toUpperCase());
            }
        }

        // Check whether completed course codes exist
        for (String code : completed) {
            if (!courseIndex.contains(code)) {
                throw new IllegalArgumentException(
                        "Unknown completed course: " + code
                );
            }
        }

        System.out.println("\n--- ELIGIBLE COURSES ---");

        boolean found = false;

        for (int i = 0; i < courseCount; i++) {
            Course candidate = courses[i];
            String candidateCode = candidate.getCode();

            // Skip courses already completed
            if (completed.contains(candidateCode)) {
                continue;
            }

            boolean eligible = true;
            // Check all direct prerequisites
            for (int j = 0; j < courseCount; j++) {
                for (int neighbor : graph.adj(j)) {
                    if (neighbor == i && !completed.contains(courses[j].getCode())) {
                        eligible = false;
                    }
                }
            }
            if (eligible) {
                System.out.println(candidate);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No eligible courses found.");
        }
    }

    // Create a graph containing only existing courses
    public Digraph getActiveGraph() {
        Digraph activeGraph = new Digraph(courseCount);
        for (int i = 0; i < courseCount; i++) {
            for (int neighbor : graph.adj(i)) {
                activeGraph.addEdge(i, neighbor);
            }
        }
        return activeGraph;
    }
    public void removeCourse(String courseCode) {
        if (courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }
        courseCode = courseCode.trim().toUpperCase();

        Integer index = courseIndex.get(courseCode);

        if (index == null) {
            throw new IllegalArgumentException("Course not found.");
        }
        Course[] updatedCourses = new Course[courses.length];
        int newCount = 0;
        for (int i = 0; i < courseCount; i++) {
            if (i != index) {
                updatedCourses[newCount++] = courses[i];
            }
        }
        Digraph updatedGraph = new Digraph(courses.length);
        SeparateChainingHashST<String, Integer> updatedIndex =
                new SeparateChainingHashST<>();
        for (int i = 0; i < newCount; i++) {
            updatedIndex.put(updatedCourses[i].getCode(), i);
        }

        for (int v = 0; v < courseCount; v++) {
            if (v == index) continue;
            for (int w : graph.adj(v)) {
                if (w == index) continue;
                int newV = v > index ? v - 1 : v;
                int newW = w > index ? w - 1 : w;
                updatedGraph.addEdge(newV, newW);
            }
        }
        courses = updatedCourses;
        courseCount = newCount;
        graph = updatedGraph;
        courseIndex = updatedIndex;
        System.out.println("Course removed successfully.");
    }
}
