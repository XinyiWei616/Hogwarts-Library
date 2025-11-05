import java.util.ArrayList;
import java.util.List;

public class SpellBook{
    private int serialNumber;
    private String title;
    private String inventor;
    private String type;
    private Student renter;
    private List<Integer> history;

    public SpellBook(int serial_number){
        this.setSerialNumber(serial_number);
        this.setTitle(getTitle());
        this.setInventor(getInventor());
        this.setType(getType());
        this.setRenter(getRenter());
        this.setHistory(new ArrayList<Integer>());
    }

    public boolean available() {
        if (this.getRenter() != null) {
            return false;
        }
        else{
            return true;}
    }

    public void setTitle(String title){
        this.title = title;
    }
    public String getTitle(){
        return this.title;
    }
    public void setType(String type){
        this.type = type;
    }
    public String getType(){
        return this.type;
    }
    public void setInventors(String inventor){
        this.setInventor(inventor);
    }
    public String getInventors(){
        return this.getInventor();
    }
    public void setRenter(Student renter){
        this.renter = renter;
    }
    public Student getRenter(){
        return this.renter;
    }

    public String getShortString(){
        String format= this.getTitle() + " (" + this.getInventor() +")";
        return format;
    }


    public void shortString() {
        System.out.println(this.getTitle() + " (" + this.getInventor() +")");
    }

    public void longString() {
        System.out.println(this.getSerialNumber() + ": " + this.getTitle() + " (" + this.getInventor() + ", " + this.getType() + ")");
        if (this.available()) {
            System.out.println("Currently available.");
        } else {
            System.out.println("Rented by: " + this.getRenter().getNumber() +".");
        }
    }

    public void history(int serialNumber){
        if (serialNumber == this.getSerialNumber()){

            if(this.getHistory().isEmpty()){System.out.println("No rental history.");}

            else{
                for(int num: this.getHistory()){
                    System.out.println(num);
                }
            }
        }
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getInventor() {
        return inventor;
    }

    public void setInventor(String inventor) {
        this.inventor = inventor;
    }

    public List<Integer> getHistory() {
        return history;
    }

    public void setHistory(List<Integer> history) {
        this.history = history;
    }
}





















