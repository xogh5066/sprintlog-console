/*
 문장 주석입니다.
 * 자료형 연습 파일 — 범위, 넘침, 리터럴, 실수 오차, 문자와 숫자.
 */
public class TypesPractice {
    public static void main(String[] args) {
        System.out.println("[1] 정수 자료형의 범위");
        System.out.println("byte  최댓값: " + Byte.MAX_VALUE);
        System.out.println("int   최댓값: " + Integer.MAX_VALUE);
        System.out.println("long  최댓값: " + Long.MAX_VALUE);

        System.out.println("[2] 넘치면 어떻게 될까(오버플로)");
        int maxInt = Integer.MAX_VALUE;
        System.out.println("int 최댓값 + 1 = " + (maxInt + 1));

        System.out.println("[3] 리터럴 표기");
        long yearlySeconds = 31_536_000L;
        float ratio = 0.75f;
        System.out.println("1년(초): " + yearlySeconds);
        System.out.println("float 값: " + ratio);

        System.out.println("[4] 실수의 오차");
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));

        System.out.println("[5] 문자와 숫자");
        char grade = 'A';
        System.out.println("'A' + 1 = " + (grade + 1));
        System.out.println("(char) ('A' + 1) = " + (char) (grade + 1));
    }
}