import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class FileRepository {
    private final File myFile = new File("todo-list.dat");

    public void save(List<Todo> todos) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(myFile))) {
            oos.writeObject(todos);
        } catch (IOException e) {
            System.out.println("Error while saving tasks: " + e.getMessage());
        }
    }

   
    public List<Todo> load() {
        if (!myFile.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(myFile))) {
            return (List<Todo>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error while loading tasks: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
