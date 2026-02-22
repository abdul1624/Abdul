class Student {
    int roll = 103;
}

class TheoryMarks extends Student {
    void showTheory() {
        System.out.println("Theory Marks: 88");
    }
}

class PracticalMarks extends Student {
    void showPractical() {
        System.out.println("Practical Marks: 92");
    }
}

public class HierarchicalDemo {
    public static void main(String[] args) {
        TheoryMarks t = new TheoryMarks();
        PracticalMarks p = new PracticalMarks();

        System.out.println("Roll No: " + t.roll);
        t.showTheory();
        p.showPractical();
    }
}