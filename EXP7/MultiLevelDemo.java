class Student {
    int roll = 102;
}

class Marks extends Student {
    int m1 = 70, m2 = 60;
}

class Result extends Marks {
    void showTotal() {
        int total = m1 + m2;
        System.out.println("Roll No: " + roll);
        System.out.println("Total Marks: " + total);
    }
}

public class MultiLevelDemo {
    public static void main(String[] args) {
        Result r = new Result();
        r.showTotal();
    }
}