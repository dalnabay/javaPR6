import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ReplaceFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите новый текст:");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("data.txt", false)) {
            writer.write(text);
            System.out.println("Содержимое файла заменено");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
