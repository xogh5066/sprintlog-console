/*
 * 반복문 연습 파일 1 — for 기본, for 로 누적하기, 중첩 for.
 * 뽀모도로 = 25분 집중하고 5분 쉬는 공부법. [1] 은 그 한 번을 다섯 번 세어 본다.
 * 실행하기 전에 각 덩어리의 결과를 먼저 예측해 보고 돌린다.
 */
public class ForPractice {
    public static void main(String[] args) {
        System.out.println("[1] for 기본 — 1부터 5까지");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + "번째 뽀모도로 완료");
        }

        System.out.println("[2] for 로 누적하기 — 7일 동안 매일 40분");
        int weekTotal = 0;
        for (int day = 1; day <= 7; day++) {
            weekTotal += 40;
        }
        System.out.println("일주일 합계: " + weekTotal + "분");

        System.out.println("[3] 중첩 for — 3주 x 5일 출석표");
        for (int week = 1; week <= 3; week++) {
            System.out.print(week + "주차 ");
            for (int day = 1; day <= 5; day++) {
                System.out.print("■");
            }
            System.out.println();
        }
    }
}