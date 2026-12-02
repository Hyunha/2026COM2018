package chapters.week14.payroll2;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class PayrollWriter {
    private PrintWriter pw;

    public PayrollWriter(String fileName) {
        try {
            pw = new PrintWriter(new FileWriter(fileName, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        pw.close();
    }

    public void printCheck(String name, int payment) {
        pw.println(name + "," + payment);
    }

    public void printCheck(String s) {
        pw.println(s);
    }

    public static void main(String[] args) {
        PayrollWriter pw = new PayrollWriter("payroll.out.csv");
        String[] names = {"홍길동", "전우치", "임꺽정"};
        int[] hours = { 24,40,36};
        int[] payrates = {18000,15000,13000};

        for(int i = 0; i < names.length; i++) {
            pw.printCheck(names[i], hours[i] * payrates[i]);
        }

        pw.printCheck("!");
        pw.close();
    }
}
