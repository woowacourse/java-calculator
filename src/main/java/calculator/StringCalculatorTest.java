package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    @Test
    @DisplayName("빈 문자열은 0을 반환")
    void emptyStringReturnsZero() {
        assertEquals(0, StringCalculator.add(""));
        assertEquals(0, StringCalculator.add(null));
    }

    @Test
    @DisplayName("쉼표 또는 콜론 구분자 합계")
    void sumWithCommaAndColon() {
        assertEquals(3, StringCalculator.add("1,2"));
        assertEquals(6, StringCalculator.add("1,2,3"));
        assertEquals(6, StringCalculator.add("1,2:3"));
    }

    @Test
    @DisplayName("커스텀 구분자 한 글자 지원: //;\\n1;2;3 -> 6")
    void customDelimiterSingleChar() {
        assertEquals(6, StringCalculator.add("//;\n1;2;3"));
        assertEquals(10, StringCalculator.add("//|\n3|7"));
    }

    @Test
    @DisplayName("커스텀 구분자 형식 오류")
    void customDelimiterFormatError() {
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("//;"));
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("//\n1"));
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("//@@\n1@@2"));

    }

    @Test
    @DisplayName("비숫자 또는 빈 토큰(예: 1,,2)은 예외")
    void invalidTokensThrow() {
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("a,1"));
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("1,,2"));
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("1,:2"));
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("//;\n1;;2"));
    }

    @Test
    @DisplayName("음수는 허용되지 않음")
    void negativeNotAllowed() {
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("-1,2"));
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add("//;\n-3;4"));
    }

    @Test
    @DisplayName("공백이 섞여 있어도 숫자로 해석 가능")
    void spacesTrimOk() {
        assertEquals(6, StringCalculator.add(" 1 , 2 : 3 "));
        assertEquals(3, StringCalculator.add("//;\n 1 ; 2 "));
    }
}
