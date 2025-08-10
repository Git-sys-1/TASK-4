import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class NotesManager {
    private static final String FILE_NAME = "notes.txt";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        ensureFileExists(); // Make sure file is there before starting

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Notes Manager ---");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Search Notes");
            System.out.println("4. Delete Note");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addNote(sc);
                case 2 -> viewNotes();
                case 3 -> searchNotes(sc);
                case 4 -> deleteNote(sc);
                case 5 -> System.out.println("Exiting... Bye!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    // Ensure file exists at start
    private static void ensureFileExists() {
        File file = new File(FILE_NAME);
        try {
            if (file.createNewFile()) {
                System.out.println("Notes file created: " + FILE_NAME);
            }
        } catch (IOException e) {
            System.out.println("Error creating notes file: " + e.getMessage());
        }
    }

    // Add note with timestamp
    private static void addNote(Scanner sc) {
        System.out.print("Enter your note: ");
        String note = sc.nextLine();
        String timestamp = DATE_FORMAT.format(new Date());
        String noteWithTime = "[" + timestamp + "] " + note;

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(noteWithTime + System.lineSeparator());
            System.out.println("Note saved successfully!");
        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }

    // View all notes
    private static void viewNotes() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int count = 1;
            System.out.println("\n--- Your Notes ---");
            while ((line = br.readLine()) != null) {
                System.out.println(count++ + ". " + line);
            }
            if (count == 1) System.out.println("No notes found.");
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }
    }

    // Search notes by keyword
    private static void searchNotes(Scanner sc) {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine().toLowerCase();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int count = 1;
            boolean found = false;
            System.out.println("\n--- Search Results ---");
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(keyword)) {
                    System.out.println(count + ". " + line);
                    found = true;
                }
                count++;
            }
            if (!found) System.out.println("No matching notes found.");
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }
    }

    // Delete a note
    private static void deleteNote(Scanner sc) {
        List<String> notes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                notes.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
            return;
        }

        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }

        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }

        System.out.print("Enter note number to delete: ");
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > notes.size()) {
            System.out.println("Invalid note number.");
            return;
        }

        notes.remove(num - 1);

        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (String n : notes) {
                fw.write(n + System.lineSeparator());
            }
            System.out.println("Note deleted successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
