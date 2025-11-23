import java.util.ArrayList;
import java.util.List;

class MergeSortStudents {
    public static List<Student> mergeSort(List<Student> list) {
        if (list.size() <= 1) {
            return list;
        }

        int mid = list.size() / 2;
        List<Student> left = mergeSort(new ArrayList<>(list.subList(0, mid)));
        List<Student> right = mergeSort(new ArrayList<>(list.subList(mid, list.size())));

        return merge(left, right);
    }

    private static List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                merged.add(left.get(i));
                i++;
            } else {
                merged.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            merged.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            merged.add(right.get(j));
            j++;
        }

        return merged;
    }

    public static void main(String[] args) {
        List<Student> list1 = new ArrayList<>();
        list1.add(new Student(2, "Иван Иванов", 4.2));
        list1.add(new Student(5, "Петр Петров", 3.8));
        list1.add(new Student(8, "Мария Сидорова", 4.5));

        List<Student> list2 = new ArrayList<>();
        list2.add(new Student(1, "Анна Козлова", 3.9));
        list2.add(new Student(3, "Сергей Волков", 4.8));
        list2.add(new Student(6, "Ольга Новикова", 4.1));

        // Объединяем списки
        List<Student> combined = new ArrayList<>();
        combined.addAll(list1);
        combined.addAll(list2);

        // Сортируем объединенный список
        List<Student> sorted = mergeSort(combined);

        System.out.println("Объединенный отсортированный список студентов:");
        for (Student student : sorted) {
            System.out.println(student);
        }
    }
}