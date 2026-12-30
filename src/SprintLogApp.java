public class SprintLogApp {

    public static void main(String[] args) {
        System.out.println("Hello, SprintLog!");
        // 오늘의 학습 기록 하나
        String title = "Java 변수와 자료형";
        int typeCode = 1; // 1. 강의, 2. 실습, 3. 독서
        int minutes = 90;
        char focusGrade = 'B';
        boolean isPublic = true;

        System.out.println("=== SprintLog ===");
        System.out.println("내용: " + title);
        System.out.println("종류 코드: " + typeCode);
        System.out.println("학습 시간: " + minutes + "분");
        System.out.println("집중도: " + focusGrade);
        System.out.println("공개: " + isPublic);

    }

}