package endmeplz;

import java.util.LinkedList;

public class LinkedListTest {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();
        cities.add("Техас");
        cities.add("Калифорния");
        cities.add("Аляска");

        cities.addFirst("Вашингтон");
        cities.addLast("Огайо");
        System.out.println("Список штатов США: " + cities);

        System.out.println("Первый штат: " + cities.getFirst());
        System.out.println("Последний штат: " + cities.getLast());
        cities.removeFirst();
        cities.removeLast();
        System.out.println("После удаления первого и последнего: " + cities);
        cities.offer("Колорадо");
        System.out.println("Peek (посмотрели первый): " + cities.peek());
        System.out.println("Poll (достали и удалили первый): " + cities.poll());
        System.out.println("Итоговый список: " + cities);
    }
}
