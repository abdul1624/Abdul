interface Theory {
    int m1 = 75;
}

interface Practical {
    int m2 = 85;
}

class Result implements Theory, Practical {
    void display() {
        System.out.println("Total Marks: " + (m1 + m2));
    }
}

public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        Result obj = new Result();
        obj.display();
    }
}