import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        Scanner sc = new Scanner(System.in);

        int totalMinutes = 0; // 오늘 기록한 학습 시간 합계
        int recordCount = 0; // 오늘 기록한 개수

        int maxRecords = 10;
        String[] titles = new String[maxRecords];
        int[] typeCodes = new int[maxRecords];
        int[] studyMinutes = new int[maxRecords];
        char[] focusGrades = new char[maxRecords];
        boolean[] publicFlags = new boolean[maxRecords];
        String[] dayNames = {"월", "화", "수", "목", "금", "토", "일"};
        int[][] weeklyMinutes = {
                {60, 90, 0, 45, 120, 30, 0},
                {0, 0, 0, 0, 0, 0, 0}
        };


        System.out.println("=== SprintLog ===");
        int today;
        do {
            System.out.print("오늘 요일(1 -> 월 ~ 7 -> 일): ");
            today = Integer.parseInt(sc.nextLine());
        } while (today < 1 || today > 7);
        while (true) {
            System.out.println();
            System.out.println("1. 학습 기록 추가");
            System.out.println("2. 오늘 요약 보기");
            System.out.println("3. 기록 목록 보기");
            System.out.println("4. 주간 학습표 보기");
            System.out.println("0. 종료");
            System.out.print("메뉴를 고르세요: ");
            int menu = Integer.parseInt(sc.nextLine());

            if (menu == 0) {
                System.out.println("오늘도 수고했어요. 내일 또 만나요!");
                break;
            }
            // 고른 기능 실행

            switch (menu) {
                case 1 -> {
                    if (recordCount == titles.length) {
                        System.out.println("기록은 " + titles.length + "개까지만 담을 수 있습니다.");
                        continue;
                    }

                    System.out.print("오늘 공부한 내용: ");
                    String title = sc.nextLine();
                    System.out.print("기록 종류 (1. 강의, 2. 실습, 3. 독서): ");
                    int typeCode = Integer.parseInt(sc.nextLine());
                    System.out.print("학습 시간(분): ");
                    int minutes = Integer.parseInt(sc.nextLine());
                    if (minutes <= 0) {
                        System.out.println("학습 시간은 1분 이상이어야 합니다. 메뉴로 돌아갑니다.");
                        continue; // while 문에서 continue는 증감식 동작이 아니라 반복문 처음으로 돌아갑니다.
                    }
                    String gradeInput;
                    do {
                        System.out.print("집중도(A, B, C): ");
                        gradeInput = sc.nextLine();
                    } while (!gradeInput.equals("A") && !gradeInput.equals("B") && !gradeInput.equals("C"));
                    char focusGrade = gradeInput.charAt(0);

                    System.out.print("공개할까요?(true, false): ");
                    boolean isPublic = Boolean.parseBoolean(sc.nextLine());

                    // 계산
                    int hours = minutes / 60;                              // ① 산술
                    int restMinutes = minutes % 60;                        // ① 산술

                    // switch 괄호 안에는 정수(int), char, 문자열, enum 타입만 들어갈 수 있음 (실수 안됨!)
                    String typeName = switch (typeCode) {
                        case 1 -> "강의";
                        case 2 -> "실습";
                        case 3 -> "독서";
                        default -> "기타";
                    };

                    String studyLevel;
                    if (minutes >= 120) {
                        studyLevel = "집중 학습";
                    } else if (minutes >= 60) {
                        studyLevel = "충분한 학습";
                    } else if (minutes >= 30) {
                        studyLevel = "짧은 학습";
                    } else {
                        studyLevel = "맛보기 학습";
                    }

                    titles[recordCount] = title;
                    typeCodes[recordCount] = typeCode;
                    studyMinutes[recordCount] = minutes;
                    focusGrades[recordCount] = focusGrade;
                    publicFlags[recordCount] = isPublic;

                    totalMinutes += minutes;
                    recordCount++;

                    // 출력
                    System.out.println();
                    System.out.println("[기록 완료]");
                    System.out.println("내용: " + title);
                    System.out.println("종류: " + typeName);
                    System.out.printf("학습 시간: %d시간 %d분 (%s)\n", hours, restMinutes, studyLevel);
                    System.out.println("집중도: " + focusGrade);
                    if (isPublic) {
                        if (focusGrade == 'A' && minutes >= 60) {
                            System.out.println("공개: 예 (추천 기록)");
                        } else {
                            System.out.println("공개: 예");
                        }
                    } else {
                        System.out.println("공개: 아니오");
                    }

                    if (focusGrade == 'C' || minutes < 30) {
                        System.out.println("복습 추천: 내일 한번 더 훑어보세요.");
                    }

                }
                case 2 -> {
                    if (recordCount == 0) {
                        System.out.println("아직 오늘 기록이 없습니다.");
                    } else {
                        double achievementRate = (double) totalMinutes / dailyGoalMinutes * 100;
                        int filled = totalMinutes * 10 / dailyGoalMinutes; // 10칸 중 채울 칸 수
                        if (filled > 10) {
                            filled = 10;
                        }

                        System.out.println();
                        System.out.println("[오늘 요약]");
                        System.out.println("기록 수: " + recordCount + "개");
                        System.out.printf("총 학습 시간: %d시간 %d분\n", totalMinutes / 60, totalMinutes % 60);
                        System.out.printf("목표 달성률: %.2f%%\n", achievementRate);

                        for (int i = 0; i < 10; i++) {
                            if (i < filled) {
                                System.out.print("■");
                            } else {
                                System.out.print("□");
                            }
                        }
                        System.out.println();
                        if (totalMinutes >= dailyGoalMinutes) {
                            System.out.println("목표 달성! 오늘 목표를 채웠어요.");
                        } else {
                            System.out.println("목표까지 남은 시간: " + (dailyGoalMinutes - totalMinutes) + "분");
                        }

                    }
                }
                case 3 -> {
                    if (recordCount == 0) {
                        System.out.println("아직 오늘 기록이 없습니다.");
                        continue;
                    }
                    System.out.println();
                    System.out.println("[기록 목록]");
                    for (int i = 0; i < recordCount; i++) {
                        System.out.printf("%d. %s - %d분 (집중도: %C)", i+1, titles[i], studyMinutes[i], focusGrades[i]);
                        if (publicFlags[i]) {
                            System.out.print(" 공개");
                        }
                        System.out.println();
                    }
                }
                case 4 -> {
                    weeklyMinutes[1][today - 1] = totalMinutes;
                    System.out.println();
                    System.out.println("[주간 학습표(분)]");
                    for (String dayName : dayNames) {
                        System.out.print("\t" + dayName);
                    }
                    System.out.println("\t합계");
                    for (int week = 0; week < weeklyMinutes.length; week++) {
                        if (week == 0) {
                            System.out.println("지난 주");
                        } else {
                            System.out.println("이번 주");
                        }
                        int weekTotal = 0;
                        for (int dayMinutes : weeklyMinutes[week]) {
                            System.out.print("\t" + dayMinutes);
                            weekTotal += dayMinutes;
                        }
                        System.out.println("\t" + weekTotal);
                    }
                }
                default -> System.out.println("없는 메뉴입니다. 다시 골라 주세요.");
            }
        }

    }
}


