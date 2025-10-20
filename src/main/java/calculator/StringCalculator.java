package calculator;

import java.util.regex.Pattern;

public class StringCalculator {

    public static int add(String input) {

        if (input == null || input.isEmpty()) {
            return 0;
        }

        String numbers = input;
        String customDelimiter = null;

        // 커스텀 구분자 처리
        if (numbers.startsWith("//")) {
            int newlineIdx = numbers.indexOf('\n');
            if (newlineIdx < 0) { // '\n'이 없으면 형식 오류
                throw new IllegalArgumentException("잘못된 값: " + input);
            }

            customDelimiter = numbers.substring(2, newlineIdx);

            // 구분자가 없거나 한 글자 이상이면 오류
            if (customDelimiter.isEmpty() || customDelimiter.length() != 1) {
                throw new IllegalArgumentException("잘못된 값: " + input);
            }

            numbers = numbers.substring(newlineIdx + 1);
        }

        // 기본 구분자 + 커스텀 구분자 포함
        String regex = (customDelimiter != null)
                ? "[,:]|" + Pattern.quote(customDelimiter)
                : "[,:]";

        // 빈 토큰도 보존(-1)
        String[] tokens = numbers.split(regex, -1);

        long sum = 0;
        for (String token : tokens) {
            if (token.isEmpty()) { // "1,,2" 등
                throw new IllegalArgumentException("잘못된 값: " + input);
            }

            String t = token.trim();
            int value;
            try {
                value = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 값: " + input);
            }

            if (value < 0) {
                throw new IllegalArgumentException("잘못된 값: " + input);
            }

            sum += value;
            if (sum > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("합계가 너무 큽니다: " + sum);
            }
        }

        return (int) sum;
    }
}
