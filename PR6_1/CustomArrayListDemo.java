public class CustomArrayListDemo {
    public static void main(String[] args) {
        MyArrayList<String> names = new MyArrayList<>();

        names.add("Anna");
        names.add("Petr");
        names.add("Maria");
        names.add("Ivan");
        names.add("Olga");
        names.add("Sergey");

        System.out.println("Моя коллекция: " + names);
        System.out.println("Элемент с индексом 2: " + names.get(2));
        System.out.println("Количество элементов: " + names.size());

        names.remove(1);

        System.out.println("После удаления: " + names);
    }
}
