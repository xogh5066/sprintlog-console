/*
 * 반복문 연습 파일 2 — while, do-while, break 와 continue.
 * 실행하기 전에 각 덩어리의 결과를 먼저 예측해 보고 돌린다.
 */
public class WhilePractice {
    public static void main(String[] args) {
        System.out.println("[4] while — 300분을 채우려면 며칠?");
        int total = 0;
        int days = 0;
        while (total < 300) {
            total += 45;
            days++;
        }
        System.out.println(days + "일 걸림 (합계 " + total + "분)");

        System.out.println("[5] do-while — 조건이 처음부터 거짓이어도");
        int count = 10;
        do {
            System.out.println("do-while 본문 실행: count = " + count);
            count++;
        } while (count < 5);
        while (count < 5) {
            System.out.println("while 본문 실행: count = " + count);
            count++;
        }
        System.out.println("두 반복문이 끝난 뒤: count = " + count);

        System.out.println("[6] break 와 continue");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println("<- 첫 번째 반복문");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println("<- 두 번째 반복문");
    }
}