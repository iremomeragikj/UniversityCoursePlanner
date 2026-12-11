
public class CourseData {

    public static void loadCourses(CoursePlanner planner) {

        if (planner == null) {
            throw new IllegalArgumentException("Planner cannot be null.");
        }

        // IBU Computer Engineering courses
        // Course credits are ECTS credits.

        // First year
        planner.addCourse(new Course("ENG101", "English Language I", 5));
        planner.addCourse(new Course("PR101", "Communication Skills", 5));
        planner.addCourse(new Course("MATH101", "Mathematics I", 5));
        planner.addCourse(new Course("PHYS101", "Physics I", 5));
        planner.addCourse(new Course("IE101", "Introduction to Engineering", 5));
        planner.addCourse(new Course("CE102", "Introduction to Programming", 5));
        planner.addCourse(new Course("MATH102", "Mathematics II", 5));
        planner.addCourse(new Course("PHYS102", "Physics II", 5));
        planner.addCourse(new Course("ENG102", "English Language II", 5));

        // Second year
        planner.addCourse(new Course("MATH204", "Discrete Mathematics", 6));
        planner.addCourse(new Course("MATH201", "Linear Algebra", 5));
        planner.addCourse(new Course("EE202", "Circuit Theory I", 5));
        planner.addCourse(new Course("CE201", "Advanced Programming", 5));
        planner.addCourse(new Course("CE302", "Data Structures", 6));
        planner.addCourse(new Course("CE202", "Algorithms", 6));
        planner.addCourse(new Course("STA201", "Probability and Statistics", 5));
        planner.addCourse(new Course("MATH203", "Mathematical Modeling", 5));

        // Third year
        planner.addCourse(new Course("CE301", "Object Oriented Programming", 6));
        planner.addCourse(new Course("CE305", "Database Design and Management", 6));
        planner.addCourse(new Course("CE308", "Data Mining", 4));
        planner.addCourse(new Course("CE407", "Software Engineering", 4));
        planner.addCourse(new Course("CE304", "Operating Systems", 6));

        // Fourth year
        planner.addCourse(new Course("CE409", "Formal Languages and Automata", 4));
        planner.addCourse(new Course("CE401", "Data Communications and Networks", 6));
        planner.addCourse(new Course("CE490", "Project I", 6));


        // 40 proposed academic prerequisite relationships
        // These are project assumptions, not official IBU rules.

        // Mathematics progression
        planner.addPrerequisite("MATH101", "MATH102");
        planner.addPrerequisite("MATH101", "MATH201");
        planner.addPrerequisite("MATH102", "MATH204");
        planner.addPrerequisite("MATH201", "MATH203");
        planner.addPrerequisite("MATH101", "STA201");
        planner.addPrerequisite("MATH102", "MATH203");

        // Physics and engineering progression
        planner.addPrerequisite("PHYS101", "PHYS102");
        planner.addPrerequisite("IE101", "EE202");
        planner.addPrerequisite("PHYS102", "EE202");

        // Programming progression
        planner.addPrerequisite("CE102", "CE201");
        planner.addPrerequisite("CE102", "CE301");
        planner.addPrerequisite("CE201", "CE301");

        // Data Structures and Algorithms
        planner.addPrerequisite("CE102", "CE302");
        planner.addPrerequisite("CE201", "CE302");
        planner.addPrerequisite("MATH204", "CE302");
        planner.addPrerequisite("CE302", "CE202");
        planner.addPrerequisite("MATH204", "CE202");

        // Formal Languages and Automata
        planner.addPrerequisite("CE202", "CE409");
        planner.addPrerequisite("MATH204", "CE409");

        // Database Systems
        planner.addPrerequisite("CE302", "CE305");
        planner.addPrerequisite("CE201", "CE305");
        planner.addPrerequisite("CE305", "CE308");

        // Operating Systems
        planner.addPrerequisite("CE302", "CE304");
        planner.addPrerequisite("EE202", "CE304");

        // Computer Networks
        planner.addPrerequisite("CE302", "CE401");
        planner.addPrerequisite("CE201", "CE401");
        planner.addPrerequisite("CE202", "CE401");

        // Data Mining
        planner.addPrerequisite("CE302", "CE308");
        planner.addPrerequisite("STA201", "CE308");
        planner.addPrerequisite("MATH203", "CE308");
        planner.addPrerequisite("MATH204", "CE308");
        planner.addPrerequisite("CE202", "CE308");

        // Software Engineering
        planner.addPrerequisite("CE201", "CE407");
        planner.addPrerequisite("CE301", "CE407");
        planner.addPrerequisite("CE302", "CE407");

        // Final project preparation
        planner.addPrerequisite("CE305", "CE490");
        planner.addPrerequisite("CE304", "CE490");
        planner.addPrerequisite("CE407", "CE490");
        planner.addPrerequisite("CE401", "CE490");
        planner.addPrerequisite("CE409", "CE490");
    }
}
