import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;

public class DataManager {

    private final String filePath;

    public DataManager(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Записывает список строк в файл.
     * Бросает FileOperationException при ошибках.
     */
    public void writeData(List<String> data) throws FileOperationException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : data) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Данные успешно записаны в файл: " + filePath);
        } catch (IOException e) {
            throw new FileOperationException("Ошибка при записи в файл '" + filePath + "'", e);
        }
    }

    /**
     * Читает строки из файла.
     * Бросает FileOperationException при ошибках.
     */
    public List<String> readData() throws FileOperationException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            System.out.println("Данные успешно прочитаны из файла: " + filePath);
            return lines;
        } catch (FileNotFoundException e) {
            throw new FileOperationException("Файл не найден: " + filePath, e);
        } catch (IOException e) {
            throw new FileOperationException("Ошибка при чтении файла '" + filePath + "'", e);
        }
    }

    // Вспомогательный метод: проверяет существование файла
    public boolean fileExists() {
        Path path = Paths.get(filePath);
        return Files.exists(path);
    }
}