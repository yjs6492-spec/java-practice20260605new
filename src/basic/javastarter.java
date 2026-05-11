package basic;

public class javastarter {
    public static void main(String[] args) {
        // wntjr(comments)은 프로그램의 실행에 영향을 주지 않음.
        // 인텔리제이 출력 함수 생성: sout
        System.out.println("hello world!");

        String title = "java 변수와 자료형";
        int studyminutes = 90;
        int targetminutes = 120;
        int extraminutes = 60;

        studyminutes = 80;
        boolean ispublic = true;
        char level = 'a';
        // 자바에서는 int와 int의 연산 결과는 항샹 int이다.
        // 그래서 소수점을 표현하고 싶다면 연산하고자 하는 값의 타입을 실수형(double)로 변경.
        double progressrate = (double) studyminutes / targetminutes;
        boolean isenoughstudy = studyminutes >= 60;


        // 문자열의 덧셈 연산은 뒤에 어떤 타입이 들어와도 가능
        // 연산의 결과는 항상 문자열이다.
        System.out.println("제목: " + title);
        System.out.println("학습 시간 " + studyminutes + "분");
        System.out.println("목표 시간: " + targetminutes + "분");
        System.out.println("추가 시간: " + extraminutes);
        System.out.println("중요도: " + level);
        System.out.println("진도율: " + progressrate + "%");
        System.out.println("충분히 학습했나요?: " + isenoughstudy);






    }
    /*
    여기는 문장 주석 공간이다.
     */





}
