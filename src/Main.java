import java.util.ArrayList;

class Student {
    String id, name;
    double score;

    Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        // thêm sinh viên
        list.add(new Student("S01", "An", 8.5));
        list.add(new Student("S02", "Binh", 6.0));
        list.add(new Student("S03", "Chi", 9.2));
        list.add(new Student("S04", "Dung", 7.5));

        // Selection Sort (giảm dần theo điểm)
        for (int i = 0; i < list.size() - 1; i++) {
            int max = i;

            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j).score > list.get(max).score) {
                    max = j;
                }
            }

            Student temp = list.get(i);
            list.set(i, list.get(max));
            list.set(max, temp);
        }

        // hiển thị kết quả
        System.out.println("Student Ranking:");
        for (Student s : list) {
            System.out.println(s.id + " - " + s.name + " - " + s.score);
        }
    }
}