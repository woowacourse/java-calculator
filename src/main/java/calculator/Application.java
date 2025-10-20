package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String first = Console.readLine();
        String input = first;
        if (first != null && first.startsWith("//") && first.length() >= 3) {
            String rest = Console.readLine();
            if (rest != null) {
                input = first + "\n" + rest;
            }
        }
        int result = StringCalculator.add(input);
        System.out.println("결과 : " + result);
    }
}
