class Student {
    int roll = 104;
}

interface Sports {
    int sportMarks = 20;
}

class Marks extends Student {
    int m1 = 65, m2 = 75;
}

class Result extends Marks implements Sports {
    void display() {
        int total = m1 + m2 + sportMarks;
        System.out.println("Roll No: " + roll);
        System.out.println("Total Marks with Sports: " + total);
    }
}

public class HybridDemo {
    public static void main(String[] args) {
        Result r = new Result();
        r.display();
    }
}