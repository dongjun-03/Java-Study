package chap_03;

public class _04_EscapeSequence {
    static void main(String[] args) {
        //특수문자, 이스케이프 문자
        //\n \t \\ \" \'
        System.out.println("자바가");
        System.out.println("너무");
        System.out.println("재밌어요");

        System.out.println("자바가\n너무\n재밌어요");

        System.out.println("해물파전\t9000원");//탭의 효과
        System.out.println(("김치전\t\t8000원"));//탭 2번

        System.out.println("C:\\program");//역슬래시 2번이면 역슬래시 1번써짐
        System.out.println("단비가 \"냐옹\"이라고 했어요");//큰따옴표

        // \' :작은 따옴표. 원래는 그냥 작은 따옴표 써도 되는데 작은 따옴표 자체를 문자에 넣을떄 필요
        char c='A';
        c='\'';
        System.out.println(c);
    }
}
