package chapters.week14.payroll2;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileReader;
import java.util.StringTokenizer;
import java.nio.charset.StandardCharsets;


public class PayrollReader {
    private BufferedReader br;
    private String name;
    private int hour;
    private int payrate;
    private final String EOF = "!";

    public String nameOf() {
        return name;
    }

    public int hourOf() {
        return hour;
    }

    public int payrateOf() {
        return payrate;
    }

    public PayrollReader(String name) {
        try {
            br = new BufferedReader(new FileReader(name, StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("File not found : " + name);
            throw new RuntimeException(e.toString());
        }
    }

    public void close() {
        try {
            br.close();
        } catch (IOException e) {
            System.out.println("Error closing file: " + name);
            throw new RuntimeException(e.toString());
        }
    }

    public boolean getNextRecord() {
        boolean result = false;

        try {
            String line = br.readLine();   // 더 읽을 줄이 없으면 null
            if (line != null) {
                StringTokenizer st = new StringTokenizer(line, ",");
                String s = st.nextToken().trim();
                if (!EOF.equals(s)) {
                    if (st.countTokens() == 2) {
                        name = s;
                        hour = Integer.parseInt(st.nextToken().trim());
                        payrate = Integer.parseInt(st.nextToken().trim());
                        result = true;
                    } else {
                        throw new RuntimeException(line);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + name);
        } catch (RuntimeException e) {
            System.out.println("bad record format, skip this record");
            result = getNextRecord();
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        String fileName = "payroll.csv";
        PayrollReader pr = new PayrollReader(fileName);

        while(pr.getNextRecord()) {
            String name = pr.nameOf();
            int hour = pr.hourOf();
            int payrate = pr.payrateOf();
            int payment = hour * payrate;
            System.out.println(name + "," + payment);
        }
        System.out.println("!");
        pr.close();
    }
}
