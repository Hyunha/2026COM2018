package labs.lab14.payroll.controller;

import labs.lab14.payroll.view.DialogReader;
import labs.lab14.payroll.view.PayrollReader;
import labs.lab14.payroll.view.PayrollWriter;

import javax.swing.*;

public class PayrollController {
    private String[] names;
    private int[] hours;
    private int[] payrates;
    private final int MAX_NUM = 100;

    /** 입력 파일을 읽어 급여를 계산하고 결과 파일에 기록 (제공 코드) */
    public void processPayroll(String in, String out) {
        PayrollReader reader = new PayrollReader(in);
        PayrollWriter writer = new PayrollWriter(out);
        while (reader.getNextRecord()) {
            int payment = reader.hoursOf() * reader.payrateOf();
            writer.printCheck(reader.nameOf(), payment);
        }
        writer.printCheck("!");
        reader.close();
        writer.close();
    }

    /** 세 배열을 MAX_NUM 크기로 새로 만들어 이전 데이터를 지운다 (13주차에서 작성) */
    private void reset() {
        names = new String[MAX_NUM];
        hours = new int[MAX_NUM];
        payrates = new int[MAX_NUM];
    }

    /** 입력 파일을 읽어 세 배열에 채우고, 읽은 직원 수를 반환 (13주차에서 작성) */
    private int loadData(String in) {
        reset();
        int i = 0;
        PayrollReader reader = new PayrollReader(in);
        while (reader.getNextRecord()) {
            names[i] = reader.nameOf();
            hours[i] = reader.hoursOf();
            payrates[i] = reader.payrateOf();
            i++;
        }
        reader.close();
        return i;
    }

    /** 기능 1 — 새 직원 등록 */
    public void processAddEmployee(String in) {
        int numOfEmployees = loadData(in);
        boolean updated = false;
        // TODO [실습 14-1] 이름과 시급을 입력받아 새 직원을 추가 (근무시간 0)
        //   - 직원 수가 MAX_NUM 이면 메시지를 띄우고 추가하지 않음
        //   - 이미 있는 이름이면 메시지를 띄우고 추가하지 않음
        //   - 추가했으면 입력 파일 in 을 "이름,근무시간,시급" 형식으로 갱신 (마지막 줄 "!")
    }

    /** 기능 2 — 업무시간 추가 */
    public void processAddWorkHour(String in) {
        int numOfEmployees = loadData(in);
        // TODO [실습 14-2] 직원 이름과 추가할 업무시간을 입력받아 근무시간에 누적
        //   - 없는 이름이면 오류 메시지를 띄우고 중단
        //   - 업무시간은 0 이상의 정수가 입력될 때까지 반복해서 입력받음
        //   - 변경 후 입력 파일 in 을 같은 형식으로 갱신
    }

}
