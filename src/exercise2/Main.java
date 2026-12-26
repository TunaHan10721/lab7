package exercise2;

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");
        int[] grades = {80, 95, 65};
        for (int i = 0; i < 3; i++) {
            Student graded = waitingQueue.dequeue();
            if (graded != null) {
                studentList.updateGrade(graded.studentId, grades[i]);
                System.out.println(graded.name + " graded: " + grades[i]);
            }
        }

        waitingQueue.display();

        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }

        studentList.displayForward();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();

        // Part D - Time Complexity Table:
        // Data Structure       Operation                   Best Case  Worst Case
        // Queue                Enqueue (with rear)         O(1)       O(1)
        // Queue                Dequeue                     O(1)       O(1)
        // Doubly Linked List   Insert at end (with tail)   O(1)       O(1)
        // Doubly Linked List   Search by ID                O(1)       O(n)
        // Doubly Linked List   Delete by ID                O(1)       O(n)
        // Selection Sort       sorting                     O(n^2)     O(n^2)
        // Insertion Sort       sorting                     O(n)       O(n^2)

        // Why do the sorting algorithms have different complexities?
        // Selection Sort
        // O(n^2) in all cases.
        // Because even if the list is already sorted, it still checks all remaining nodes to find the minimum every time.
        //
        // Insertion Sort:
        // Best case: O(n).
        // Because if the list is already sorted, the inner while loop does not run, so it just passes through the list once.
    }
}