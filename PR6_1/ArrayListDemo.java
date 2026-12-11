import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Anna");
        names.add("Petr");
        names.add("Maria");
        names.add(1, "Ivan");

        System.out.println("Список: " + names);
        System.out.println("Элемент с индексом 1: " + names.get(1));
        System.out.println("Количество элементов: " + names.size());
        System.out.println("Есть ли Anna: " + names.contains("Anna"));

        names.set(1, "Olga");
        names.remove("Petr");

        System.out.println("После изменений: " + names);
    }
}
