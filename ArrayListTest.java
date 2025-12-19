package endmeplz;

import java.util.ArrayList;

public class ArrayListTest {
    public static void main(String[] args) {
        ArrayList<String> color = new ArrayList<>();

        color.add("Красный");
        color.add("Синий");
        color.add("Желтый");
        color.add("Зеленый");
        System.out.println("Изначальный список: " + color);

        color.add(2, "Черный");
        System.out.println("Вставили черный на позицию 2: " + color);
        String item = color.get(1);
        System.out.println("Элемент с индексом 1: " + item);
        color.set(0, "Белый");
        System.out.println("Заменили элемент 0 на Белый: " + color);

        color.remove("Синий");
        color.remove(0);
        System.out.println("Удалили Синий и элемент 0: " + color);
        if (color.contains("Желтый")) {
            System.out.println("Если видно это сообщение, то в списке есть Желтый");
        }

        System.out.print("Конечный список: ");
        for (String fruit : color) {
            System.out.print(fruit + " ");
        }
        System.out.println("\nРазмер списка: " + color.size());
    }
}