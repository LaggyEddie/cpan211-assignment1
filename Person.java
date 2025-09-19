package assignment1;

public abstract class Person implements ParticipateHours {
    String firstName;
    String lastName;
    String title;

    public Person(String firstName, String lastName, String title) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
    }
//hi
    public abstract int calculateTotalHours();

    @Override
    public String toString() {
        return title + " " + firstName + " " + lastName + " " + calculateTotalHours();
    }
}

