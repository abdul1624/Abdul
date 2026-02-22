package cse;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class stuinfo {

    int phno, sub1, sub2, tot;
    float avg;
    String pin, name;

    public void getData() throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter PIN NO: ");
        pin = br.readLine();

        System.out.print("Enter Name: ");
        name = br.readLine();

        System.out.print("Enter Phone Number: ");
        phno = Integer.parseInt(br.readLine());

        System.out.print("Enter sub1 Marks: ");
        sub1 = Integer.parseInt(br.readLine());

        System.out.print("Enter sub2 Marks: ");
        sub2 = Integer.parseInt(br.readLine());

        tot = sub1 + sub2;
        avg = tot / 2.0f;

        System.out.println("sub1 Marks: " + sub1);
        System.out.println("sub2 Marks: " + sub2);
        System.out.println("Total Marks: " + tot);
        System.out.println("Average: " + avg);
    }

    public static void main(String[] args) throws IOException {
        stuinfo s = new stuinfo();
        s.getData();
    }
}
