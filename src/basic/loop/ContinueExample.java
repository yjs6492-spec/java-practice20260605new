package basic.loop;

public class ContinueExample {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) continue;
            // for문에서 coutinue는 증감식이 실행됨.
            // while문에서 continue는 조건식이 실행됨
            System.out.println(i + " ");

        }

        System.out.println("\n==============================================");

        int n = 1;
        while (n <= 10) {
            // while문에서 continue는 조건식으로 흐름이 이동.
            // 반복문이 끝나지 않는 문제가 발생할 수 있음!
            if (n == 5) continue;
            System.out.println(n + " ");
            n++;
        }
        System.out.println("\n반복문 종료!");



    }
}
