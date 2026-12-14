import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class StorageManager implements StorageOperations {
    private static final String FILE_NAME = "notes.txt";
    @Override
    public void writeNote(personlanote note) {
        // true enables appending so old notes are never overwritten
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(note.getDetails());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error saving note: " + e.getMessage());
        }
    }
    @Override
    public String loadNotes() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return "No saved notes found yet.";
        }
        StringBuilder content = new StringBuilder();
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            return "Error reading notes: " + e.getMessage();
        }
        String result = content.toString().trim();
        return result.isEmpty() ? "No saved notes found yet." : result;
    }
}
