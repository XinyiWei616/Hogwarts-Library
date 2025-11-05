import java.io.*;
import java.util.*;

public class Archive {
    /**
     * use LinkedHashMap to search spellbooks and students quickly
     * by the serial number and number
     * also linkedhashmap is better than hashmap in a library scenario
     * because it keeps the adding order
     */
    LinkedHashMap<Integer, SpellBook> spellbooks = new LinkedHashMap<>();
    LinkedHashMap<Integer, Student> students = new LinkedHashMap<>();
    LinkedHashMap<String, Integer> numcopy = new LinkedHashMap<>();

    // initial the first added student
    int studentNumber = 100000;

    /**
     * use in type<> and inventor<>
     * sort the title of books
     */

    // List all spellbooks in short format
    public void listBooks(LinkedHashMap<Integer, SpellBook> spellbooks) {
        if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("No spellbooks in system.");
            return;
        }

        for (SpellBook book : spellbooks.values()) {
            book.shortString();
        }
    }


    // List all spellbooks in long format with blank line after each book
    public void listBooksLong(LinkedHashMap<Integer, SpellBook> spellbooks) {
        if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("No spellbooks in system.");
            return;
        }
        // add blank line between each spellbooks
        List <SpellBook> sortedBooks = new ArrayList<SpellBook> (spellbooks.values());
        for (int i = 0; i < sortedBooks.size(); i++){
            sortedBooks.get(i).longString();
            if (i != sortedBooks.size() - 1)
            {System.out.println();}
        }
    }

    // add student
    public void addStudent(String name) {
        int i = studentNumber;
        Student s = new Student(i);
        s.setName(name);

        students.put(i, s);
        studentNumber++;
    }

    /**
     * Adds spellbooks from a CSV collection file to the archive.
     *
     * <p>The CSV file should have the format:
     * <code>&lt;serial number&gt;,&lt;title&gt;,&lt;inventor&gt;,&lt;type&gt;</code>
     * The first line is skipped (header). Empty lines are ignored.
     *
     * <p>Each new spellbook is added only if its serial number is not already in the archive.
     * After processing, prints the number of spellbooks successfully added.
     *
     * @param filename the path to the CSV file containing spellbook data
     */
    public void addSpellbookCollection(String filename) {
        try {
            Scanner sc = new Scanner(new File(filename));
            int count = 0;
            if(sc.hasNextLine()){sc.nextLine().trim();}

            while (sc.hasNextLine()) {

                String line = sc.nextLine().replace("\uFEFF", "")
                        .trim();
                if(line.isEmpty()) {continue;}
                String[] parts = line.split(",");
                int serial = Integer.parseInt(parts[0]);
                String title = parts[1];
                String inventor = parts[2];
                String type = parts[3];

                if (!spellbooks.containsKey(serial)) {

                    SpellBook sb = new SpellBook(serial);

                    sb.setTitle(title);
                    sb.setInventors(inventor);
                    sb.setType(type);
                    spellbooks.put(serial, sb);
                    count++;
                }
            }

            if (count == 0){ System.out.println("No spellbooks have been added to the system.\n");}
            else{System.out.println(count+" spellbooks successfully added.\n");}
            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("No such collection.\n");
        }
    }

    public void addSpellbook(int serialnumber, String filename) {
        try {
            Scanner sc = new Scanner(new File(filename));
            if(sc.hasNextLine()){sc.nextLine();}
            boolean find = false;

            while (sc.hasNextLine()) {
                String line = sc.nextLine().replace("\uFEFF", "")
                        .trim();
                if(line.isEmpty()) {continue;}
                String[] parts = line.split(",");
                int serial = Integer.parseInt(parts[0]);
                String title = parts[1];
                String inventor = parts[2];
                String type = parts[3];


                if (serial == serialnumber){
                    if (!spellbooks.containsKey(serial)){

                        SpellBook sb = new SpellBook(serial);

                        sb.setTitle(title);
                        sb.setInventors(inventor);
                        sb.setType(type);
                        spellbooks.put(serial, sb);}
                    else {System.out.println("user: Spellbook already exists in system.");}
                    find = true;
                    break;
                }
            }
            // serial != serialnumber
            if (!find) {System.out.println("user: No such spellbook in file.");}
            sc.close();
        }catch (FileNotFoundException e) {
            System.out.println("user: No such file.");}
    }

    /**
     * Count the quantity of each spellbook in system and return a sorted map
     *
     * <p>Each spellbook is identified by its short string format (title + inventor). The method:
     * <ul>
     *   <li>Counts how many times each unique spellbook appears in the input HashMap.</li>
     *   <li>Sorts the books first by title, then by inventor.</li>
     *   <li>Returns a LinkedHashMap preserving the sorted order with the count of copies.</li>
     * </ul>
     *
     * @param spellbooks a HashMap of spellbooks where the key is the serial number
     * @return a LinkedHashMap mapping each spellbook's short string to its copy count, sorted by title and inventor
     */
    public HashMap<String, Integer> numCopy(HashMap<Integer, SpellBook> spellbooks) {

        for (SpellBook book : spellbooks.values()) {
            String key = book.getShortString();
            if (numcopy.containsKey(key)) {
                int oldCount = numcopy.get(key);
                numcopy.put(key, oldCount + 1);
            } else {
                numcopy.put(key, 1);}
        }
        List <String> sortedbook = new ArrayList<String>(numcopy.keySet());
        Collections.sort(sortedbook,(a,b) -> {
            int aIdx = a.indexOf('(');
            int bIdx = b.indexOf('(');

            String aTitle = a.substring(0,aIdx).trim();
            String bTitle = b.substring(0,bIdx).trim();

            String aInventor = a.substring(aIdx+1,a.length()-1).trim();
            String bInventor = b.substring(bIdx+1,b.length()-1).trim();

            int cmp = aTitle.compareTo(bTitle);
            if(cmp == 0) {cmp = aInventor.compareTo(bInventor);}
            return cmp;
        });

        LinkedHashMap < String, Integer> smap = new LinkedHashMap<String, Integer> ();
        for (String s: sortedbook){
            smap.put(s,numcopy.get(s));
        }

        return smap;
    }

    /**
     * List all types of spellbooks added into the system and print out types after sorted
     *<p>
     * Method: Store all types in set to avoid duplicate and add them to list to sort
     * print out each type in the list
     */
    public void listTypes(HashMap<Integer, SpellBook> spellbooks) {
        //not empty
        if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("No spellbooks in system.");
        }
        // traverse all SpellBook
        else{
            Set<String> typeSet = new HashSet<>();

            for (SpellBook book : spellbooks.values()) {
                typeSet.add(book.getType());
            }

            // change set to list and order them
            List<String> sortedTypes = new ArrayList<>(typeSet);
            Collections.sort(sortedTypes);

            for (String type : sortedTypes) {
                System.out.println(type);}
        }
    }

    /** Same as list type
     * change type to inventors
     * @param spellbooks objects
     */
    public void listInventors(HashMap<Integer, SpellBook> spellbooks) {
        if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("No spellbooks in system.");
        }

        else{
            Set<String> inventorSet = new HashSet<>();

            for (SpellBook book : spellbooks.values()) {
                inventorSet.add(book.getInventors());
            }

            List<String> sortedInventors = new ArrayList<>(inventorSet);
            Collections.sort(sortedInventors);

            for (String inventor : sortedInventors) {
                System.out.println(inventor);
            }
        }
    }

    /**
     * Prints all spellbooks of a specified type in alphabetical order.
     *
     * <p>The method searches through all spellbooks in the archive and collects
     * those whose type matches the provided type (case-insensitive). The matching
     * spellbooks are displayed using their short string format (title + inventor),
     * sorted alphabetically by title and inventor.
     *
     * <p>If there are no spellbooks in the system, or if none match the given type,
     * an appropriate message is printed.
     *
     * @param type the type of spellbooks to search for (e.g., "Charm", "Potion")
     */
    public void bookType(String type){
        if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("No spellbooks in system.");
        }
        else{
            List<SpellBook> sameType = new ArrayList<>();

            for (SpellBook b: spellbooks.values()){
                if (b.getType().equalsIgnoreCase(type)){sameType.add(b);}
            }

            List <String> books = new ArrayList<String> ();
            for(SpellBook b: sameType) {books.add(b.getShortString());}
            Collections.sort(books);

            for(String s: books){
                System.out.println(s);
            }
            if (sameType.isEmpty()){System.out.println("No spellbooks with type "+type+".");}
        }
    }

    /** Same as bookType
     * change type to inventor
     *@param inventor the inventor of spellbooks to search for
     */
    public void bookInventor(String inventor){
        if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("No spellbooks in system.");
        }
        else{
            List <SpellBook> sameInventor = new ArrayList<SpellBook> ();
            for (SpellBook b: spellbooks.values()){

                if (b.getInventor().trim().equalsIgnoreCase(inventor.trim())){sameInventor.add(b);}
            }

            List <String> books = new ArrayList<String> ();
            for(SpellBook b: sameInventor) {books.add(b.getShortString());}
            Collections.sort(books);
            for(String s: books){
                System.out.println(s);
            }

            if(sameInventor.isEmpty()) {System.out.println("No spellbooks by "+ inventor+".");}
        }
    }

    /**
     * Allows a student to rent a spellbook from the archive.
     *
     * <p>The method performs several checks before renting:
     * <ul>
     *   <li>Whether any students exist in the system.</li>
     *   <li>Whether the specified student exists.</li>
     *   <li>Whether any spellbooks exist in the system.</li>
     *   <li>Whether the specified spellbook exists.</li>
     *   <li>Whether the spellbook is currently available.</li>
     *   <li>Whether the student has already rented this book.</li>
     * </ul>
     *
     * <p>If all checks pass, the spellbook is assigned to the student and added to
     * the student's list of rented books.
     *
     * @param number the student number of the renting student
     * @param serialnumber the serial number of the spellbook to rent
     */
    public void rent(int number, int serialnumber) {
        // No students in the system
        if (students == null || students.isEmpty()) {
            System.out.println("user: No students in system.");
            return;
        }
        else if (!students.containsKey(number)) {
            System.out.println("user: No such student in system.");
            return;
        }

        // No spellbooks in the system
        else if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("user: No spellbooks in system.");
            return;
        }
        else if (!spellbooks.containsKey(serialnumber)) {
            System.out.println("user: No such spellbook in system.");
            return;
        }
        else {
            Student student = students.get(number);
            SpellBook book = spellbooks.get(serialnumber);

            if (book.available()) {
                book.setRenter(student);

                if (student.getRentBook() == null) {
                    student.setRentBook(new ArrayList<>());
                }

                if (student.getRentBook().contains(book)) {
                    System.out.println("user: You already rent this book.");
                    return;
                }

                student.getRentBook().add(book);
                System.out.println("user: Success.");
            } else {
                System.out.println("user: Spellbook is currently unavailable.");
            }
        }
    }


    /**
     * Allows a student to return (relinquish) a rented spellbook to the archive.
     *
     * <p>The method performs several checks before returning:
     * <ul>
     *   <li>Whether any students exist in the system.</li>
     *   <li>Whether any spellbooks exist in the system.</li>
     *   <li>Whether the specified student exists.</li>
     *   <li>Whether the specified spellbook exists.</li>
     *   <li>Whether the spellbook is currently rented by the student.</li>
     * </ul>
     *
     * <p>If all checks pass, the spellbook is removed from the student's current
     * rented list, added to their rental history, and the spellbook's renter is cleared.
     *
     * @param number the student number of the returning student
     * @param serialnumber the serial number of the spellbook to return
     */
    public void relinquish(int number, int serialnumber) {
        if (students == null || students.isEmpty()) {
            System.out.println("user: No students in system.");
            return;
        } else if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("user: No spellbooks in system.");
            return;
        } else if (!students.containsKey(number)) {
            System.out.println("user: No such student in system.");
            return;
        } else if (!spellbooks.containsKey(serialnumber)) {
            System.out.println("user: No such spellbook in system.");
            return;
        } else {
            Student s = students.get(number);
            SpellBook book = spellbooks.get(serialnumber);

            if (book.getRenter() == null || book.getRenter().getNumber() != number) {
                System.out.println("user: Unable to return spellbook.");
                return;
            } else {
                book.getHistory().add(number);
                s.getRentHistory().add(book);

                book.setRenter(null);
                s.getRentBook().remove(book);

                System.out.println("user: Success.");
            }
        }
    }



    /**
     * Allows a student to return all spellbooks they currently have rented.
     *
     * <p>The method performs the following checks:
     * <ul>
     *   <li>Whether any students exist in the system.</li>
     *   <li>Whether the specified student exists.</li>
     *   <li>Whether there are any spellbooks in the system.</li>
     * </ul>
     *
     * <p>All spellbooks currently rented by the student are returned:
     * <ul>
     *   <li>The student is removed as the renter.</li>
     *   <li>The spellbooks are added to the student's rental history.</li>
     *   <li>The spellbooks' history is updated.</li>
     * </ul>
     *
     * <p>If there are no spellbooks in the system or the student has no rented books,
     * an appropriate success message is printed.
     *
     * @param number the student number of the student returning all spellbooks
     */
    public void relinquishAll(int number) {
        if (students == null || students.isEmpty()) {
            System.out.println("user: No students in system.");
            return;
        } else if (!students.containsKey(number)) {
            System.out.println("user: No such student in system.");
            return;
        } else {
            Student s = students.get(number);
            if (spellbooks.isEmpty()) {
                if (s.getRentBook().isEmpty()) {
                    System.out.println("user: Success.");
                    return;
                }
                System.out.println("user: No spellbooks in system.");
                return;
            }

            List<SpellBook> toRemove = new ArrayList<>();
            for (SpellBook b : s.getRentBook()) {
                if (b.getRenter() != null && b.getRenter().getNumber() == number) {
                    b.getHistory().add(number);
                    s.getRentHistory().add(b);
                    b.setRenter(null);
                    toRemove.add(b);
                }
            }

            s.getRentBook().removeAll(toRemove);
            System.out.println("user: Success.");
        }
    }



    /**
     * Saves all spellbooks in the archive to a CSV file.
     *
     * <p>The CSV file will include a header row with the columns:
     * <code>serialNumber,title,inventor,type</code>. Each spellbook in the system
     * is written as a separate line in the file.
     *
     * <p>If there are no spellbooks in the system, a message is printed and no file
     * is created. If the file cannot be opened for writing, an error message is printed.
     *
     * @param filename the path and name of the CSV file to save the spellbook collection
     */
    public void saveCollection(String filename) {
        if (spellbooks == null || spellbooks.isEmpty()) {
            System.out.println("user: No spellbooks in system.");
            return;
        } else {
            try (FileWriter writer = new FileWriter(filename)) {
                // write CSV header
                writer.write("serialNumber,title,inventor,type\n");

                // write each spellbook as a CSV line
                for (SpellBook b : spellbooks.values()) {
                    writer.write(
                            b.getSerialNumber() + "," +
                                    b.getTitle() + "," +
                                    b.getInventors() + "," +
                                    b.getType() + "\n");
                }

                System.out.println("user: Success.");
            } catch (IOException e) {
                System.out.println("user: Cannot open file.");
            }
        }
    }


    public static void main(String[] args) {
        // TODO: main program loop
        Archive archive = new Archive();
        Scanner sc = new Scanner(System.in);
        while (true) {

            if(!sc.hasNextLine()) break;
            String input = sc.nextLine().trim();
            String[] parts = input.trim().split("\\s+");

            if (input.equalsIgnoreCase("EXIT")){
                System.out.println("user: Ending Archive process.");
                break;}

            else if(input.equalsIgnoreCase("COMMANDS")) {
                System.out.println("user: EXIT ends the archive process");
                System.out.println("COMMANDS outputs this help string");
                System.out.println();
                System.out.println("LIST ALL [LONG] outputs either the short or long string for all spellbooks");
                System.out.println("LIST AVAILABLE [LONG] outputs either the short or long string for all available spellbooks");
                System.out.println("NUMBER COPIES outputs the number of copies of each spellbook");
                System.out.println("LIST TYPES outputs the name of every type in the system");
                System.out.println("LIST INVENTORS outputs the name of every inventor in the system");
                System.out.println();
                System.out.println("TYPE <type> outputs the short string of every spellbook with the specified type");
                System.out.println("INVENTOR <inventor> outputs the short string of every spellbook by the specified inventor");
                System.out.println();
                System.out.println("SPELLBOOK <serialNumber> [LONG] outputs either the short or long string for the specified spellbook");
                System.out.println("SPELLBOOK HISTORY <serialNumber> outputs the rental history of the specified spellbook");
                System.out.println();
                System.out.println("STUDENT <studentNumber> outputs the information of the specified student");
                System.out.println("STUDENT SPELLBOOKS <studentNumber> outputs the spellbooks currently rented by the specified student");
                System.out.println("STUDENT HISTORY <studentNumber> outputs the rental history of the specified student");
                System.out.println();
                System.out.println("RENT <studentNumber> <serialNumber> loans out the specified spellbook to the given student");
                System.out.println("RELINQUISH <studentNumber> <serialNumber> returns the specified spellbook from the student");
                System.out.println("RELINQUISH ALL <studentNumber> returns all spellbooks rented by the specified student");
                System.out.println();
                System.out.println("ADD STUDENT <name> adds a student to the system");
                System.out.println("ADD SPELLBOOK <filename> <serialNumber> adds a spellbook to the system");
                System.out.println();
                System.out.println("ADD COLLECTION <filename> adds a collection of spellbooks to the system");
                System.out.println("SAVE COLLECTION <filename> saves the system to a csv file");
                System.out.println();
                System.out.println("COMMON <studentNumber1> <studentNumber2> ... outputs the common spellbooks in students' history");
                System.out.println();

            }

            else if (input.equalsIgnoreCase("LIST ALL")) {
                System.out.print("user: ");
                archive.listBooks(archive.spellbooks);
                System.out.println();

            } else if (input.equalsIgnoreCase("LIST ALL LONG")) {
                System.out.print("user: ");
                archive.listBooksLong(archive.spellbooks);
                System.out.println();
            } else if (input.equalsIgnoreCase("LIST AVAILABLE")) {
                System.out.print("user: ");
                if(archive.spellbooks.isEmpty()) {System.out.println("No spellbooks in system.");}
                else{
                    int count = 0;
                    for (SpellBook book : archive.spellbooks.values()) {
                        if (book.available()) {book.shortString();
                            count++;}
                    }
                    if(count == 0) {System.out.println("No spellbooks available.");}
                }
                System.out.println();
            }else if (input.equalsIgnoreCase("LIST AVAILABLE LONG")){
                System.out.print("user: ");
                if(archive.spellbooks.isEmpty()) {System.out.println("No spellbooks in system.");}
                else{
                    List<SpellBook> books = new ArrayList<>(archive.spellbooks.values());
                    List<SpellBook> avaBooks = new ArrayList<>();
                    int count = 0;
                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).available()) {
                            avaBooks.add(books.get(i));
                            count ++;}
                    }
                    if (count == 0) {System.out.println("No spellbooks available.");}
                    else{
                        for(int i = 0; i< avaBooks.size(); i++){

                            if (i != avaBooks.size()-1) {
                                avaBooks.get(i).longString();
                                System.out.println();
                            }
                            else{avaBooks.get(i).longString();}
                        }
                    }
                }
                System.out.println();
            }
            // sorted order
            else if (input.equalsIgnoreCase("NUMBER COPIES")) {
                HashMap<String, Integer> num = archive.numCopy(archive.spellbooks);
                if(num.isEmpty()) {System.out.println("user: No spellbooks in system.");
                    System.out.println();}
                else {
                    System.out.print("user: ");
                    for (HashMap.Entry<String, Integer> entry : num.entrySet()) {
                        String s = entry.getKey();
                        int count = entry.getValue();
                        System.out.println(s +": "+count);
                    }
                    System.out.println();
                }
            } else if (input.equalsIgnoreCase("LIST TYPES")) {
                System.out.print("user: ");
                archive.listTypes(archive.spellbooks);
                System.out.println();
            } else if (input.equalsIgnoreCase("LIST INVENTORS")) {
                System.out.print("user: ");
                archive.listInventors(archive.spellbooks);
                System.out.println();
            }else if (parts[0].equalsIgnoreCase("TYPE")){
                System.out.print("user: ");
                archive.bookType(parts[1]);
                System.out.println();
            }else if (parts[0].equalsIgnoreCase("INVENTOR")) {
                System.out.print("user: ");
                StringBuilder inventorName = new StringBuilder();
                for (int i = 1; i < parts.length; i++) {
                    if (i > 1) inventorName.append(" ");
                    inventorName.append(parts[i]);
                }
                archive.bookInventor(inventorName.toString());
                System.out.println();
            }

            else if (parts[0].equalsIgnoreCase("SPELLBOOK")) {
                // Case 1: SPELLBOOK HISTORY <serialNumber>

                if (parts[1].equalsIgnoreCase("HISTORY")) {

                    int serial = Integer.parseInt(parts[2]);
                    //cannot find the spellbook
                    if (!archive.spellbooks.containsKey(serial)) {
                        System.out.println("user: No such spellbook in system.");
                        System.out.println();
                    }

                    else{
                        SpellBook b = archive.spellbooks.get(serial);
                        System.out.print("user: ");
                        b.history(serial);

                        System.out.println();}
                }

                // Case 2: SPELLBOOK <serialNumber> [LONG]
                else {
                    // any book in system
                    if (archive.spellbooks == null|| archive.spellbooks.isEmpty()) {
                        System.out.println("user: No spellbooks in system.");
                        System.out.println();}
                    else{
                        int serial = Integer.parseInt(parts[1]);
                        SpellBook b = archive.spellbooks.get(serial);
                        if (archive.spellbooks.containsKey(serial)) {
                            if (parts.length == 3 && parts[2].equalsIgnoreCase("LONG")) {
                                System.out.print("user: ");
                                b.longString();
                                System.out.println();
                            } else {
                                System.out.print("user: ");
                                b.shortString();
                                System.out.println();
                            } // without specific book
                        } else {
                            System.out.println("user: No such spellbook in system.");
                            System.out.println();
                        }
                    }
                }
            }

            else if (parts[0].equalsIgnoreCase("STUDENT")) {
                // Case 1: STUDENT SPELLBOOKS <studentNumber>

                if (parts.length > 2 && parts[1].equalsIgnoreCase("SPELLBOOKS")) {
                    int studentNumber = Integer.parseInt(parts[2]);
                    // no student in system
                    if (archive.students == null || archive.students.isEmpty()) {
                        System.out.println("user: No students in system.");
                        System.out.println();
                    }
                    //have student in system except one
                    else if (!archive.students.containsKey(studentNumber)) {
                        System.out.println("user: No such student in system.");
                        System.out.println();
                    }
                    //have this student but not renting
                    else {
                        Student s = null;
                        s = archive.students.get(studentNumber);

                        if (s != null && s.getRentBook().isEmpty()) {
                            System.out.println("user: Student not currently renting.");
                            System.out.println();
                        }
                        //have this student and renting
                        else {
                            System.out.print("user: ");
                            if (s != null) {
                                for (SpellBook b : s.getRentBook()) {
                                    System.out.println(b.getTitle() + " (" + b.getInventors() + ")");
                                }
                            }
                            System.out.println();
                        }
                    }
                }

                // Case 2: STUDENT <studentNumber>
                else if (parts.length < 3) {
                    if (archive.students == null || archive.students.isEmpty()) {
                        System.out.println("user: No students in system.");
                        System.out.println();
                    } else {
                        int studentNumber = Integer.parseInt(parts[1]);

                        if (!archive.students.containsKey(studentNumber)) {
                            System.out.println("user: No such student in system.");
                            System.out.println();
                        } else {
                            Student s = archive.students.get(studentNumber);
                            if (s != null) {
                                System.out.print("user: ");
                                System.out.println(studentNumber + ": " + s.getName());
                                System.out.println();
                            }
                        }
                    }
                }


                // Case 3: STUDENT HISTORY <studentNumber>
                else if (parts[1].equalsIgnoreCase("HISTORY")) {
                    // check if there are students
                    if (archive.students == null || archive.students.isEmpty()) {
                        System.out.println("user: No students in system.");
                        System.out.println();
                    } else {
                        int studentNumber = Integer.parseInt(parts[2]);

                        // check if the student exists
                        if (!archive.students.containsKey(studentNumber)) {
                            System.out.println("user: No such student in system.");
                            System.out.println();
                        } else {
                            // retrieve the student
                            Student s = archive.students.get(studentNumber);

                            // if found, print their history
                            if (s != null) {
                                System.out.print("user: ");
                                s.history();
                                System.out.println();
                            }
                        }
                    }
                }
            }

                // Case 1: RENT <studentNumber> <serialNumber>
            else if (parts[0].equalsIgnoreCase("RENT")) {
                int studentNumber = Integer.parseInt(parts[1]);
                int serialNumber = Integer.parseInt(parts[2]);
                archive.rent(studentNumber,serialNumber);
                System.out.println();
            }
            // Case 1: RELINQUISH <studentNumber><serialNumber>
            else if (parts[0].equalsIgnoreCase("RELINQUISH")) {
                // Case 2: RELINQUISH ALL <studentNumber>
                if (parts[1].equalsIgnoreCase("ALL")){
                    int studentNumber = Integer.parseInt(parts[2]);
                    archive.relinquishAll(studentNumber);
                    System.out.println();
                }else{
                    int studentNumber = Integer.parseInt(parts[1]);
                    int serialNumber = Integer.parseInt(parts[2]);
                    archive.relinquish(studentNumber,serialNumber);
                    System.out.println();
                }
            }

            // ADD STUDENT<name>

            else if (parts[0].equalsIgnoreCase("ADD")&&parts[1].equalsIgnoreCase("STUDENT")) {
                StringBuilder name = new StringBuilder();
                for (int i = 2; i < parts.length; i++) {
                    if (i > 2) name.append(" ");
                    name.append(parts[i]);
                }
                String stname = name.toString();
                archive.addStudent(stname);
                System.out.println("user: Success.\n");
            } else if (parts[0].equalsIgnoreCase("ADD")&& parts[1].equalsIgnoreCase("COLLECTION"))
            // ADD COLLECTION <filename>
            {  System.out.print("user: ");
                archive.addSpellbookCollection(parts[2]);

            }
            else if(parts[0].equalsIgnoreCase("ADD")&& parts[1].equalsIgnoreCase("SPELLBOOK")){
                // ADD SPELLBOOK<filename><serialNumber>
                boolean find = false;
                int serial = Integer.parseInt(parts[3]);
                if (archive.spellbooks.containsKey(serial)) {find = true; }
                archive.addSpellbook(serial, parts[2]);

                SpellBook b = archive.spellbooks.get(serial);

                if(!find && b != null){

                    System.out.print("user: Successfully added: ");
                    System.out.println(b.getTitle() + " (" + b.getInventor() +").");}

                System.out.println();
            }




            else if (parts[0].equalsIgnoreCase("SAVE")) {

                String filename = parts[2];
                archive.saveCollection(filename);
                System.out.println();
            }

            else if (parts[0].equalsIgnoreCase("COMMON")) {
                boolean hasError = false;

                if (archive.students == null || archive.students.isEmpty()) {
                    System.out.println("user: No students in system.");
                    hasError = true;
                } else if (archive.spellbooks == null || archive.spellbooks.isEmpty()) {
                    System.out.println("user: No spellbooks in system.");
                    hasError = true;
                }
                // more than 2 students
                else if (parts.length < 3) {hasError = true;}

                if (!hasError) {
                    // collect all student numbers
                    Set<Integer> studentNumbers = new HashSet<>();
                    List<Student> studentsList = new ArrayList<>();
                    for (int i = 1; i < parts.length; i++) {
                        int num = Integer.parseInt(parts[i]);

                        // check whether has duplicate student or not
                        if (studentNumbers.contains(num)) {
                            System.out.println("user: Duplicate students provided.");
                            hasError = true;
                            break;
                        }
                        studentNumbers.add(num);

                        Student s = archive.students.get(num);
                        if (s == null) {
                            System.out.println("user: No such student in system.");
                            hasError = true;
                            break;
                        }
                        studentsList.add(s);
                    }

                    if (!hasError) {
                        // set the first student's rent history as initial common set
                        Set<SpellBook> commonBooks = new HashSet<>(studentsList.get(0).getRentHistory());

                        // serach student by student to find the repeated items
                        for (int i = 1; i < studentsList.size(); i++) {
                            commonBooks.retainAll(new HashSet<>(studentsList.get(i).getRentHistory()));
                        }

                        if (commonBooks.isEmpty()) {
                            System.out.println("user: No common spellbooks.");
                        } else {
                            // sorted the output of common books
                            List<String> output = new ArrayList<>();
                            for (SpellBook b : commonBooks) {
                                output.add(b.getTitle() + " (" + b.getInventors() + ")");
                            }
                            Collections.sort(output);
                            System.out.print("user: ");
                            for (String s : output) {
                                System.out.println(s);
                            }
                        }
                    }
                }
                // add blank line after command
                System.out.println();
            }


        }

    }
}


