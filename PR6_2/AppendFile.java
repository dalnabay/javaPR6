import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AppendFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для добавления:");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("data.txt", true)) {
            writer.write(System.lineSeparator());
            writer.write(text);
            System.out.println("Текст добавлен в конец файла");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
