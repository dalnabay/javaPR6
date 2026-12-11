import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();

        names.add("Anna");
        names.add("Petr");
        names.addLast("Maria");
        names.addFirst("Ivan");

        System.out.println("Список: " + names);
        System.out.println("Первый элемент: " + names.getFirst());
        System.out.println("Последний элемент: " + names.getLast());

        names.removeFirst();
        names.removeLast();

        System.out.println("После удаления: " + names);
        System.out.println("Количество элементов: " + names.size());
    }
}
