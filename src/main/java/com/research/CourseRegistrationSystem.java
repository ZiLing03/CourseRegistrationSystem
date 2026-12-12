import java.util.Set;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class CourseRegistrationSystem {

    public static void main(String[] args) {

        // TASK 1: CONCURRENT LIST
        System.out.println("\n========== TASK 1: CONCURRENT LIST ==========");

        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();

        String[] courses = {
                "STIWK3014",
                "STIA1113",
                "STQS1013",
                "STIN1013",
                "STID1103"
        };

        // Create 50 registration records
        int i = 1;

        while (i <= 50) {

            String studentId = String.format("S%04d", 1000 + i);

            String courseCode;

            if (i <= 15) {
                courseCode = courses[0];
            } else if (i <= 27) {
                courseCode = courses[1];
            } else if (i <= 37) {
                courseCode = courses[2];
            } else if (i <= 44) {
                courseCode = courses[3];
            } else {
                courseCode = courses[4];
            }

            String registration = studentId + " - " + courseCode;

            registrationList.add(registration);

            i++;
        }

        // Display all registration records
        System.out.println("\nAll Registration Records:");

        for (String registration : registrationList) {
            System.out.println(registration);
        }

        // Display total registration requests
        System.out.println("\nTotal Registration Requests: " + registrationList.size());

        // Check whether a specific registration exists
        String searchRegistration = "S1001 - STIWK3014";

        System.out.println("Registration Exists: " + registrationList.contains(searchRegistration));

        // Check whether a specific course exists
        String searchCourse = "STIWK3014";

        boolean courseExists = registrationList.stream()
                .anyMatch(registration -> registration.contains(searchCourse));

        System.out.println("Course " + searchCourse + " Exists: " + courseExists);

        // Retrieve registration at index 10
        System.out.println("Registration at Index 10: " + registrationList.get(10));


        // TASK 2: CONCURRENT SET
        System.out.println("\n========== TASK 2: CONCURRENT SET ==========");

        Set<String> courseSet = ConcurrentHashMap.newKeySet();

        // Add course codes
        courseSet.add("STIWK3014");
        courseSet.add("STIA1113");
        courseSet.add("STQS1013");
        courseSet.add("STIN1013");
        courseSet.add("STID1103");

        // Attempt to add duplicate course codes
        System.out.println("\nAdding Duplicate STIWK3014: "
                + courseSet.add("STIWK3014"));

        System.out.println("Adding Duplicate STIA1113: "
                + courseSet.add("STIA1113"));

        // Display unique course codes
        System.out.println("\nUnique Course Codes:");

        for (String course : courseSet) {
            System.out.println(course);
        }

        // Check whether course exists
        System.out.println("\nDoes STQS1013 Exist? " + courseSet.contains("STQS1013"));

        // Remove a course code
        System.out.println("Removing STID1103: " + courseSet.remove("STID1103"));

        // Display total unique courses
        System.out.println("Total Unique Courses: " + courseSet.size());


        // TASK 3: CONCURRENT MAP
        System.out.println("\n========== TASK 3: CONCURRENT MAP ==========");

        ConcurrentHashMap<String, String> studentCourseMap = new ConcurrentHashMap<>();

        // Create 50 student registration records
        int c = 1;

        while (c <= 50) {

            String studentId = String.format("S%04d", 1000 + c);
            String courseCode;

            if (c <= 15) {
                courseCode = courses[0];
            } else if (c <= 27) {
                courseCode = courses[1];
            } else if (c <= 37) {
                courseCode = courses[2];
            } else if (c <= 44) {
                courseCode = courses[3];
            } else {
                courseCode = courses[4];
            }

            studentCourseMap.put(studentId, courseCode);
            c++;
        }

        // Display total student records
        System.out.println("\nTotal Student Records: " + studentCourseMap.size());

        // Retrieve course registered by a student
        String studentId = "S1001";

        System.out.println("Course Registered by " + studentId + ": " + studentCourseMap.get(studentId));

        // Update course registration
        String updateStudent = "S1002";

        String oldCourse = studentCourseMap.get(updateStudent);

        studentCourseMap.replace(updateStudent, "STQS1013");

        System.out.println("\nUpdating Course for " + updateStudent);
        System.out.println("Old Course: " + oldCourse);
        System.out.println("New Course: " + studentCourseMap.get(updateStudent));

        // Check whether student ID exists
        System.out.println("\nDoes S1005 Exist? " + studentCourseMap.containsKey("S1005"));

        // Remove student registration
        System.out.println("Removing S1050: " + studentCourseMap.remove("S1050"));

        // Display all student registrations
        System.out.println("\nAll Student Registrations:");

        for (Map.Entry<String, String> entry : studentCourseMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // TASK 4: CONCURRENT QUEUE
        System.out.println("\n========== TASK 4: CONCURRENT QUEUE ==========");

        ConcurrentLinkedQueue<String> registrationQueue = new ConcurrentLinkedQueue<>();

        // Add registration requests
        int q = 1;

        while (q <= 8) {

            registrationQueue.offer("Request-" + q + ": Student S" + (1100 + q) + " requests course registration");

            q++;
        }

        // Display first waiting request
        System.out.println("\nFirst Request Waiting:");
        System.out.println(registrationQueue.peek());

        // Process registration requests one by one
        System.out.println("\nProcessing Registration Requests:");

        while (!registrationQueue.isEmpty()) {

            String request = registrationQueue.poll();

            if (request != null) {
                System.out.println("Processed: " + request);
            }
        }

        // Check whether queue is empty
        System.out.println("\nIs Queue Empty? " + registrationQueue.isEmpty());


        // TASK 5: PARALLEL STREAM ANALYSIS
        System.out.println("\n========== TASK 5: PARALLEL STREAM ANALYSIS ==========");

        // Store course registration counts
        ConcurrentHashMap<String, Long> courseCounts = new ConcurrentHashMap<>();

        // Process student registrations using Parallel Stream
        studentCourseMap.entrySet()
                .parallelStream()
                .forEach(entry -> {

                    String course = entry.getValue();

                    // Count students for each course
                    courseCounts.merge(course, 1L, Long::sum);

                    // Display thread names
                    System.out.println(
                            "Processing Student: " + entry.getKey()
                                    + " | Thread: "
                                    + Thread.currentThread().getName()
                    );
                });

        // Display number of students per course
        System.out.println("\nStudents Registered for Each Course:");

        for (Map.Entry<String, Long> entry : courseCounts.entrySet()) {

            System.out.println(entry.getKey() + " = " + entry.getValue() + " students");
        }

        // Identify the most popular course
        String mostPopularCourse = "";
        long highestCount = 0;

        for (Map.Entry<String, Long> entry : courseCounts.entrySet()) {

            if (entry.getValue() > highestCount) {

                highestCount = entry.getValue();
                mostPopularCourse = entry.getKey();
            }
        }

        System.out.println("\nMost Popular Course: " + mostPopularCourse);

        System.out.println("Total Students: " + highestCount);

        // Count total registrations using Parallel Stream
        long total = studentCourseMap.values()
                .parallelStream()
                .filter(course -> course != null)
                .count();

        System.out.println("\nTotal Registrations Analysed: " + total);

        System.out.println("\n========== PROGRAM COMPLETED ==========");
    }
}
