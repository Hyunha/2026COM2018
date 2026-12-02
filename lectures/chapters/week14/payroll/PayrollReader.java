package chapters.week14.payroll;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.StringTokenizer;

public class PayrollReader {
    private static final String EOF = "!";   // 모든 객체가 공유하는 값 → static
    private BufferedReader infile;
    private String name;
    private int hours, payrate;

    public PayrollReader(String fileName) {
        try {
            infile = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8));
        }
        catch (IOException e) {
            System.out.println("PayrollReader Error - bad file name: " + fileName);
            // 원인이 된 예외(e)를 함께 넘겨야 나중에 추적할 수 있다
            throw new RuntimeException("파일을 열 수 없습니다: " + fileName, e);
        }
    }

    public String nameOf() { return name; }

    public int hoursOf() { return hours; }

    public int payrateOf() { return payrate; }

    public void close() {
        try { infile.close(); }
        catch (IOException e) {
            System.out.println("PayrollReader Warning - file close failed");
        }
    }

    /** getNextRecord - 다음 레코드를 읽어 필드에 저장
     * @return - 읽었으면 true, 파일이 끝났으면 false */
    public boolean getNextRecord() {
        try {
            String line;
            while ((line = infile.readLine()) != null) {   // 더 읽을 줄이 없으면 null
                StringTokenizer t = new StringTokenizer(line, ",");
                if (!t.hasMoreTokens()) continue;          // 빈 줄은 건너뜀
                String s = t.nextToken().trim();
                if (EOF.equals(s)) return false;           // ! 을 만나면 파일의 끝
                if (t.countTokens() != 2) {                // 형식이 어긋난 줄
                    System.out.println("PayrollReader Error - bad record format: "
                            + line + " Skipping");
                    continue;                              // 건너뛰고 다음 줄로
                }
                name = s;
                hours = Integer.parseInt(t.nextToken().trim());
                payrate = Integer.parseInt(t.nextToken().trim());
                return true;
            }
        }
        catch (IOException e) {
            System.out.println("PayrollReader Error : " + e.getMessage());
        }
        catch (NumberFormatException e) {
            System.out.println("PayrollReader Error - 숫자가 아님: " + e.getMessage());
        }
        return false;
    }

    public static void main(String[] args) {
        String fileName = "payroll.csv";
        PayrollReader pr = new PayrollReader(fileName);

        while (pr.getNextRecord()) {
            String name = pr.nameOf();
            int hours = pr.hoursOf();
            int payrate = pr.payrateOf();
            int payment = hours * payrate;
            System.out.println(name + "," + payment);
        }
        System.out.println("!");
        pr.close();
    }
}
