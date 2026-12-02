import java.io.*;
import java.util.ArrayList;

// Simple file handling: save and read records
public class DataStore {
    public static void save(String fileName, ArrayList<?> records) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName));
            out.writeObject(records);
            out.close();
        } catch (Exception e) {
            System.out.println("File save error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> load(String fileName) {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName));
            ArrayList<T> records = (ArrayList<T>) in.readObject();
            in.close();
            return records;
        } catch (Exception e) {
            return new ArrayList<T>();
        }
    }
}
