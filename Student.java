// Panodbhorn Kongsanguansuk
// 690755904
// 690755904@cmu.ac.th
// "I wrote this code myself and did not use generative AI to produce any part of it."

// Requirement 1 (Student class): a Student class with private fields for the
// student ID, first name and last name, a constructor, and getter methods
public class Student {
    // Requirement 1: private fields
    private String id;
    private String firstName;
    private String lastName;
    // Requirement 1: constructor
    public Student(String id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    // Requirement 1: getter methods
    public String getId() {
        return id;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }   
}
