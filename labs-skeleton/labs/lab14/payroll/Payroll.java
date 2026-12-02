package labs.lab14.payroll;

import labs.lab14.payroll.controller.PayrollController;
import labs.lab14.payroll.view.DialogReader;

public class Payroll {
    public static void main(String[] args) {
        String nameIn = "payroll.csv";
        String nameOut = "payroll.out.csv";
        PayrollController controller = new PayrollController();

        boolean running = true;
        while (running) {
            String menu = "원하는 업무 번호(1~3)을 입력해주세요.\n1. 인원추가\n2. 업무시간등록\n3. 급여정산";
            int cmd = DialogReader.readInt(menu);
            while (cmd < 1 || cmd > 3) {          // 1~3 이 들어올 때까지 반복
                cmd = DialogReader.readInt(menu);
            }
            if (cmd == 1)      controller.processAddEmployee(nameIn);
            else if (cmd == 2) controller.processAddWorkHour(nameIn);
            else {
                controller.processPayroll(nameIn, nameOut);
                running = false;
            }
        }
    }
}
