import java.util.List;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CoursePlanner planner = new CoursePlanner(100);

        //Load Ibu Computer Engineering dataset
        CourseData.loadCourses(planner);
        System.out.println("Total courses: " + planner.getCourseCount());
        System.out.println("Total prerequisites: " + planner.getActiveGraph().E());

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   UNIVERSITY COURSE PLANNER");
            System.out.println("================================");

            System.out.println("1. Display all courses");
            System.out.println("2. Add a new course");
            System.out.println("3. Add a prerequisite");
            System.out.println("4. Display course prerequisites");
            System.out.println("5. Generate valid course order");
            System.out.println("6. Detect circular prerequisites");
            System.out.println("7. Find eligible courses");
            System.out.println("8. DFS topological sorting");
            System.out.println("9. Compare algorithm performance");
            System.out.println("10. Remove a course");
            System.out.println("11. Exit");

            System.out.print("\nEnter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        planner.displayCourses();
                        break;

                    case 2:
                        System.out.print("Enter course code: ");
                        String code = scanner.nextLine();

                        System.out.print("Enter course name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter credits: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Credits must be a number.");
                            scanner.nextLine();
                            break;
                        }

                        int credits = scanner.nextInt();
                        scanner.nextLine();

                        planner.addCourse(
                                new Course(code, name, credits)
                        );

                        System.out.println("Course added successfully!");
                        break;

                    case 3:
                        System.out.print("Enter prerequisite course code: ");
                        String prerequisite = scanner.nextLine();

                        System.out.print("Enter course that depends on it: ");
                        String dependent = scanner.nextLine();

                        planner.addPrerequisite(prerequisite, dependent);

                        System.out.println("Prerequisite added successfully!");
                        break;

                    case 4:
                        System.out.print("Enter course code: ");
                        String selectedCourse = scanner.nextLine();

                        planner.displayPrerequisites(selectedCourse);
                        break;

                    case 5:
                        System.out.println("\n--- VALID COURSE ORDER ---");

                        List<Integer> order = KahnAlgorithm.sort(
                                planner.getActiveGraph(),
                                planner.getCourseCount()
                        );

                        for (int index : order) {
                            System.out.println(planner.getCourse(index).getCode());
                        }
                        break;

                    case 6:
                        planner.displayCycle();
                        break;

                    case 7:
                        Set<String> completed = new HashSet<>();
                        System.out.println("Enter completed course codes.");

                        System.out.println("Type DONE when finished.");

                        while (true) {
                            System.out.print("Course code: ");

                            String completedCode = scanner.nextLine().trim();

                            if (completedCode.equalsIgnoreCase("DONE")) {
                                break;
                            }

                            completed.add(completedCode.toUpperCase());
                        }

                        planner.displayEligibleCourses(completed);
                        break;


                    case 8:
                        System.out.println("\n--- DFS TOPOLOGICAL ORDER ---");

                        List<Integer> dfsOrder =
                                AlgorithmComparison.dfsSort(
                                        planner.getActiveGraph()
                                );

                        for (int index : dfsOrder) {
                            System.out.println(planner.getCourse(index).getCode());
                        }
                        break;


                    case 9:
                        AlgorithmComparison.compareAlgorithms(planner.getActiveGraph());
                        break;

                    case 10:
                        System.out.print("Enter course code to remove: ");
                        String removeCode = scanner.nextLine();
                        planner.removeCourse(removeCode);
                        break;

                    case 11:
                        System.out.println("Thank you for using University Course Planner!");
                        return;

                    default:
                        System.out.println("Invalid choice. Please select 1-11.");
                }

            } catch (IllegalArgumentException |
                     IllegalStateException |
                     IndexOutOfBoundsException e) {

                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 11);

        scanner.close();
    }
}
