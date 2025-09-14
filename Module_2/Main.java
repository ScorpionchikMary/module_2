import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataManager manager = new DataManager("data.txt");

        // Данные для записи
        List<String> dataToWrite = Arrays.asList(
            "Имя: Иван",
            "Фамилия:Иванов",
            "Возраст: 25",
            "Город: Москва",
            "Email: ivan@example.com"
        );

        try {
            // Записываем данные
            manager.writeData(dataToWrite);

            // Читаем данные
            List<String> dataRead = manager.readData();
            System.out.println("\n Содержимое файла:");
            for (String line : dataRead) {
                System.out.println("  " + line);
            }

        } catch (FileOperationException e) {
            System.err.println("ОШИБКА РАБОТЫ С ФАЙЛОМ: " + e.getMessage());
            // Можно логировать или показать пользователю
            if (e.getCause() != null) {
                System.err.println("   Причина: " + e.getCause().getClass().getSimpleName() + ": " + e.getCause().getMessage());
            }
        }

        // Проверим поведение при отсутствии файла
        System.out.println("\n--- Тест: попытка чтения несуществующего файла ---");
        DataManager badManager = new DataManager("nonexistent.txt");
        try {
            badManager.readData();
        } catch (FileOperationException e) {
            System.err.println("Перехвачено исключение: " + e.getMessage());
        }
    }
}