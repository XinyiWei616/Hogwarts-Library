import java.util.ArrayList;
import java.util.List;

public class Student {
    private int number;
    private String name;
    private List<SpellBook> rentBook;
    private List<SpellBook> rentHistory;

    public Student(int number) {
        this.setNumber(number);
        this.setName(getName());
        this.setRentBook(new ArrayList<SpellBook>()); // can be more than one
        this.setRentHistory(new ArrayList<SpellBook>());

    }

    // set student name
    public void setName(String name) {
        this.name = name;
    }

    //get student name
    public String getName() {
        return this.name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public List<SpellBook> getRentBook() {
        return rentBook;
    }

    public void setRentBook(List<SpellBook> rentBook) {
        this.rentBook = rentBook;
    }

    public List<SpellBook> getRentHistory() {
        return rentHistory;
    }

    public void setRentHistory(List<SpellBook> rentHistory) {
        this.rentHistory = rentHistory;
    }

    public void history() {
        if (this.rentHistory.isEmpty()) {System.out.println("No rental history for student.");}
        else{
            for (SpellBook book : rentHistory) {
                System.out.println(book.getTitle() + " (" + book.getInventor() + ")");
            }
        }
    }
}






















