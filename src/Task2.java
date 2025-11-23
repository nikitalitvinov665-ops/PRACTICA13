import java.util.Comparator;

class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGpa(), s1.getGpa()); // По убыванию
    }

    public void quickSort(Student[] students, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(students, low, high);
            quickSort(students, low, pivotIndex - 1);
            quickSort(students, pivotIndex + 1, high);
        }
    }

    private int partition(Student[] students, int low, int high) {
        Student pivot = students[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compare(students[j], pivot) > 0) {
                i++;
                swap(students, i, j);
            }
        }
        swap(students, i + 1, high);
        return i + 1;
    }

    private void swap(Student[] students, int i, int j) {
        Student temp = students[i];
        students[i] = students[j];
        students[j] = temp;
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(1, "Иван Иванов", 4.2),
                new Student(2, "Петр Петров", 3.8),
                new Student(3, "Мария Сидорова", 4.5),
                new Student(4, "Анна Козлова", 3.9),
                new Student(5, "Сергей Волков", 4.8)
        };

        SortingStudentsByGPA sorter = new SortingStudentsByGPA();
        sorter.quickSort(students, 0, students.length - 1);

        System.out.println("Студенты отсортированы по GPA (по убыванию):");
        for (Student student : students) {
            System.out.printf("%s - GPA: %.1f\n", student.getName(), student.getGpa());
        }
    }
}