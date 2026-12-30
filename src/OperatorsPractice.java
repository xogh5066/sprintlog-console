/*
 * 연산자 연습 파일 — 단락 평가, 증감, 복합 대입, 문자열 연결, 우선순위.
 */
public class OperatorsPractice {
    public static void main(String[] args) {
        System.out.println("[1] 단락 평가");
        int studied = 90;
        int sessions = 0;
        boolean longSession = sessions != 0 && studied / sessions > 60;
        System.out.println("세션이 0개일 때 긴 세션인가? " + longSession);

        System.out.println("[2] 증감 연산자");
        int count = 5;
        int before = count++;
        System.out.println("count++ 의 값: " + before + ", 그 뒤 count: " + count);
        int after = ++count;
        System.out.println("++count 의 값: " + after + ", 그 뒤 count: " + count);

        System.out.println("[3] 복합 대입 연산자");
        int totalMinutes = 0;
        totalMinutes += 90; // totalMinutes = totalMinutes + 90;
        totalMinutes += 45;
        totalMinutes -= 15;
        System.out.println("누적 학습 시간: " + totalMinutes + "분");
        totalMinutes *= 2;
        System.out.println("두 배로: " + totalMinutes + "분");

        System.out.println("[4] 문자열 연결의 함정");
        System.out.println("합계: " + 10 + 20);
        System.out.println("합계: " + (10 + 20));
        System.out.println(10 + 20 + "분");

        System.out.println("[5] 연산자 우선순위");
        System.out.println("10 + 20 * 3 = " + (10 + 20 * 3));
        System.out.println("(10 + 20) * 3 = " + ((10 + 20) * 3));
    }
}
