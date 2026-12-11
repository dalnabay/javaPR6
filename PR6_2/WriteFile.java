import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для записи в файл:");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("data.txt", false)) {
            writer.write(text);
            System.out.println("Текст записан в файл data.txt");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
