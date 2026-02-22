class Student {
    int roll = 101;
}

class Marks extends Student {
    int m1 = 80, m2 = 90;

    void display() {
        System.out.println("Roll No: " + roll);
        System.out.println("Marks1: " + m1);
        System.out.println("Marks2: " + m2);
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Marks obj = new Marks();
        obj.display();
    }
}