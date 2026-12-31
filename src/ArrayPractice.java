import java.util.Arrays;

public class ArrayPractice {
    public static void main(String[] args) {
        System.out.println("[1] 만들고 읽기");
        int[] pomodoros = {4, 2, 6};
        System.out.println("첫 번째 칸: " + pomodoros[0]);
        System.out.println("마지막 칸: " + pomodoros[pomodoros.length - 1]);
        System.out.println("칸 수: " + pomodoros.length);

        System.out.println("[2] 고치기");
        pomodoros[1] = 5;
        pomodoros[2]++;
        System.out.println(pomodoros[0] + ", " + pomodoros[1] + ", " + pomodoros[2]);

        System.out.println("[3] 빈 배열의 처음 값");
        int[] numbers = new int[3];
        boolean[] flags = new boolean[3];
        String[] names = new String[3];
        System.out.println("int: " + numbers[0]);
        System.out.println("boolean: " + flags[0]);
        System.out.println("String: " + names[0]);

        System.out.println("[4] 향상된 for");
        int total = 0;
        for (int count : pomodoros) {
            total += count;
        }
        System.out.println("합계: " + total);
        names[0] = "민지";
        for (String name : names) {
            System.out.println("이름: " + name);
        }

        System.out.println(Arrays.toString(pomodoros));
    }
}