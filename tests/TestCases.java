public class TestCases {

    public static void main(String[] args) {
        testCycleDetection();
        testIndependentCourses();
        testInvalidCourse();
        testDuplicateCourse();
        testInvalidPrerequisite();
        testSelfPrerequisite();
    }

    public static void testCycleDetection() {
        CoursePlanner planner = new CoursePlanner(5);

        planner.addCourse(new Course("A101", "Course A", 5));
        planner.addCourse(new Course("B101", "Course B", 5));
        planner.addCourse(new Course("C101", "Course C", 5));

        planner.addPrerequisite("A101", "B101");
        planner.addPrerequisite("B101", "C101");
        planner.addPrerequisite("C101", "A101");

        System.out.println("\nTesting cycle detection:");
        planner.displayCycle();

        System.out.println("\nTesting Kahn's algorithm:");

        try {
            KahnAlgorithm.sort(planner.getActiveGraph(), planner.getCourseCount());
            System.out.println("ERROR: Algorithm should have detected a cycle.");
        } catch (IllegalStateException e) {
            System.out.println("SUCCESS: " + e.getMessage());
        }

        System.out.println("\nTesting DFS topological sorting:");

        try {
            AlgorithmComparison.dfsSort(planner.getActiveGraph());
            System.out.println("ERROR: DFS should have detected a cycle.");
        } catch (IllegalStateException e) {
            System.out.println("SUCCESS: " + e.getMessage());
        }
    }

    public static void testIndependentCourses() {
        CoursePlanner planner = new CoursePlanner(5);

        planner.addCourse(new Course("A101", "Course A", 5));
        planner.addCourse(new Course("B101", "Course B", 5));
        planner.addCourse(new Course("C101", "Course C", 5));

        System.out.println("\nTesting independent courses:");
        System.out.println("Kahn's result: "
                + KahnAlgorithm.sort(
                planner.getActiveGraph(),
                planner.getCourseCount()
        ));
        System.out.println("DFS result: "
                + AlgorithmComparison.dfsSort(planner.getActiveGraph()));
    }

    public static void testInvalidCourse() {
        System.out.println("\nTesting invalid course:");
        try {
            new Course("", "Invalid Course", 5);
            System.out.println("ERROR: Empty course code was accepted.");
        } catch (IllegalArgumentException e) {
            System.out.println("SUCCESS: " + e.getMessage());
        }

        try {
            new Course("ABC101", "Invalid Course", 0);
            System.out.println("ERROR: Invalid credits were accepted.");
        } catch (IllegalArgumentException e) {
            System.out.println("SUCCESS: " + e.getMessage());
        }
    }
    public static void testDuplicateCourse() {
        System.out.println("\nTesting duplicate courses:");
        CoursePlanner planner = new CoursePlanner(5);
        planner.addCourse(new Course("CS101", "Programming", 5));
        try {
            planner.addCourse(new Course("CS101", "Programming II", 6));
            System.out.println("ERROR: Duplicate course was accepted.");
        } catch (IllegalArgumentException e) {
            System.out.println("SUCCESS: " + e.getMessage());
        }
    }

    public static void testInvalidPrerequisite() {
        System.out.println("\nTesting invalid prerequisites:");
        CoursePlanner planner = new CoursePlanner(5);
        planner.addCourse(new Course("CS101", "Programming", 5));
        try {
            planner.addPrerequisite("UNKNOWN", "CS101");
            System.out.println("ERROR: Unknown prerequisite was accepted.");
        } catch (IllegalArgumentException e) {
            System.out.println("SUCCESS: " + e.getMessage());
        }
    }

    public static void testSelfPrerequisite() {
        System.out.println("\nTesting self-prerequisite:");

        CoursePlanner planner = new CoursePlanner(5);
        planner.addCourse(new Course("CS101", "Programming", 5));

        try {
            planner.addPrerequisite("CS101", "CS101");
            System.out.println("ERROR: Self-prerequisite was accepted.");
        } catch (IllegalArgumentException e) {
            System.out.println("SUCCESS: " + e.getMessage());
        }
    }
}
