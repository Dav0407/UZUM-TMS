package uzum.stage2;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        // Вызов задач (можно раскомментировать любую)
        wordCounter("hello world qwerty world", 2);
        twoSums(new int[]{1, 2, 5, 6, 7, 8}, 11);
        libraryDemo();
        twoPointers(new int[]{1, 1, 1, 2, 2, 3, 3, 3, 3});
    }

    // задача 1
    public static void wordCounter(String input, int n) {
        String[] words = input.split("\\s+");

        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("\n[word_counter] Слова, встречающиеся " + n + " раза:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() == n) {
                System.out.println(entry.getKey());
            }
        }
    }

    // задача 2
    public static void twoSums(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        System.out.println("\n[two_sums] Целевая сумма = " + target);
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                System.out.println(arr[left] + " + " + arr[right] + " = " + target);
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println("Пара не найдена.");
    }

    // задача 3
    public static void libraryDemo() {
        System.out.println("\n[library] Демонстрация:");
        Library library = new Library();
        library.addBook("Clean Code");
        library.addBook("Effective Java");
        library.addBook("Design Patterns");

        System.out.println("Все книги: " + library.getAllBooks());
        System.out.println("Книга с id=2: " + library.getBookById(2));
        library.deleteBook(1);
        System.out.println("После удаления id=1: " + library.getAllBooks());
    }

    // задача 4
    public static void twoPointers(int[] arr) {
        if (arr.length == 0) return;
        int index = 1; // куда вставлять следующий уникальный элемент
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[index - 1]) {
                arr[index] = arr[i];
                index++;
            }
        }

        int[] result = Arrays.copyOfRange(arr, 0, index);
        System.out.println("\n[two_pointers] Результат: " + Arrays.toString(result));
    }
}
