import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class SprintLogApp {

    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SprintLog ===");
        System.out.print("오늘 공부한 내용 : ");
        String title = sc.nextLine();
        System.out.println("기록 종류(1. 강의, 2. 실습, 3. 독서): ");
        int typeCode = Integer.parseInt(sc.nextLine());
        System.out.print("핛습 시간(분): ");
        int minutes = Integer.parseInt(sc.nextLine());
        System.out.print("집중도(A, B, C): ");
        char focusGrade = sc.nextLine().charAt(0);
        System.out.print("공개할까요? (true, false): ");
        boolean isPublic = sc.nextBoolean();


        // 계산
        int hours = minutes / 60;                              // ① 산술
        int restMinutes = minutes % 60;                        // ① 산술
        int remainingMinutes = dailyGoalMinutes - minutes;     // ① 산술
        double achievementRate = (double)minutes / dailyGoalMinutes * 100;   // 달성률
        boolean goalAchieved = minutes >= dailyGoalMinutes;    // ② 비교
        boolean deepFocusDay = goalAchieved && focusGrade == 'A';  // ③ 논리
        boolean needsReview = !goalAchieved || focusGrade == 'C';  // ③ 논리

        // 출력
        System.out.println();
        System.out.println("[오늘의 기록]");
        System.out.println("내용: " + title);
        System.out.println("종류 코드: " + typeCode);
        System.out.println("학습 시간: " + hours + "시간 " + restMinutes + "분");
        System.out.println("집중도: " + focusGrade);
        System.out.println("공개: " + isPublic);
        System.out.printf("목표 달성률: %.1f%%%n", achievementRate);
        System.out.println("목표 달성: " + goalAchieved);
        System.out.println("목표까지 남은 시간: " + remainingMinutes + "분");
        System.out.println("몰입한 날: " + deepFocusDay);
        System.out.println("복습 필요: " + needsReview);

        int month = 12;
        int day = 25;
        String anni ="크리스마스";
        System.out.println(month+"월"+day+"일은"+anni+"입니다.");
        System.out.printf("%d월 %d일은 %s입니다.\n", month, day, anni);
    }

}
