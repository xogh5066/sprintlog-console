public class SprintLogApp {

    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        // 오늘의 학습 기록 하나
        String title = "Java 변수와 자료형";
        int typeCode = 1; // 1 강의, 2 실습, 3 독서
        int minutes = 90;
        char focusGrade = 'B';
        boolean isPublic = true;

        // 계산
        int hours = minutes / 60;                              // ① 산술
        int restMinutes = minutes % 60;                        // ① 산술
        int remainingMinutes = dailyGoalMinutes - minutes;     // ① 산술
        double achievementRate = (double)minutes / dailyGoalMinutes * 100;   // 달성률
        boolean goalAchieved = minutes >= dailyGoalMinutes;    // ② 비교
        boolean deepFocusDay = goalAchieved && focusGrade == 'A';  // ③ 논리
        boolean needsReview = !goalAchieved || focusGrade == 'C';  // ③ 논리

        // 출력
        System.out.println("=== SprintLog ===");
        System.out.println("내용: " + title);
        System.out.println("종류 코드: " + typeCode);
        System.out.println("학습 시간: " + minutes + "분");
        System.out.println("학습 시간: " + hours + "시간 " + restMinutes + "분");
        System.out.println("집중도: " + focusGrade);
        System.out.println("공개: " + isPublic);
        System.out.println("목표 달성률: "+ achievementRate + "%");
        System.out.println("목표 달성률: %.2f%%\n"+ achievementRate);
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
