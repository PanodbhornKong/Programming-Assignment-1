// Panodbhorn Kongsanguansuk
// 690755904
// 690755904@cmu.ac.th
// "I wrote this code myself and did not use generative AI to produce any part of it."

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Vector;

public class P1 {
    // Requirement 4 (command-line option): decide the order from the option
    //   -n : sort by Student ID, smallest to largest
    //   -f : sort by First name, A to Z
    //   -l : sort by Last name, A to Z
    // Returns a number > 0 when student a must come after student b
    static int compareStudents(Student a, Student b, String option) {
        if (option.equals("-f")) {
            return a.getFirstName().compareTo(b.getFirstName());
        } else if (option.equals("-l")) {
            return a.getLastName().compareTo(b.getLastName());
        } else {
            return a.getId().compareTo(b.getId());
        }
    }

    // Requirement 3 (your own sort): bubble sort written by myself
    // (no Collections.sort(), Arrays.sort() or Vector.sort())
    static void bubbleSort(Vector<Student> list, String option) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < list.size() - 1 - i; j++) { 
                // compare two neighbours, swap them if they are in the wrong order
                if (compareStudents(list.get(j), list.get(j + 1), option) > 0) {
                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                } 
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        // Requirement 6 (wrong option): if the option is missing or isn't -n, -f or -l,
        // print the usage line and stop
        if (args.length < 2
                    || (!args[0].equals("-n") && !args[0].equals("-f") && !args[0].equals("-l"))) {
            System.out.println("Usage: java P1 <-n|-f|-l> <csv file>");
            return;        
        }

        // Requirement 4 (command-line option): the first argument chooses the order,
        // the second is the CSV file name (Section 2: the file name is not hard-coded)
        String option = args[0];
        String filename = args[1];

        // Extra check (not in the assignment): stop with a message if the file does not exist
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("File not found: " + filename);
            return;
        }

        // Requirement 2 (dynamic array): store all Student objects in a Vector<Student>,
        // not a fixed-size array (Section 2: the number of students is not hard-coded)
        Vector<Student> students = new Vector<Student>();

        // Section 4 tip: open the file with "UTF-8" because the file contains Thai text
        Scanner in = new Scanner(new File(filename), "UTF-8");
        int lineNumber = 0;
        while (in.hasNextLine()) {
            String line = in.nextLine();
            lineNumber++;

            // Section 2: lines 1-7 are headers, skip them. Each line from line 8 is one student
            if (lineNumber > 7) {
                // Section 2: split each line on commas, not spaces (some names contain a space)
                String[] parts =  line.split(",");

                // a student line has at least 4 fields: No., student ID, first name, last name
                if (parts.length >= 4) {
                    String id = parts[1].trim();
                    // Section 2: every first name ends with a space ("XAVIER "), remove it with trim()
                    String firstName = parts[2].trim();
                    String lastName = parts[3].trim();

                    // Requirement 1 and 2: create a Student object and add it to the Vector
                    students.add(new Student(id, firstName, lastName));

                }
            }
        }
        in.close();

        // Requirement 3 and 4: sort the students with my own sort, in the order chosen by the option
        bubbleSort(students, option);

        // Requirement 5 (output): print one student per line:
        // student ID, first name and last name, separated by one space
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println(s.getId() + " " + s.getFirstName() + " " + s.getLastName());
        }
    }
}