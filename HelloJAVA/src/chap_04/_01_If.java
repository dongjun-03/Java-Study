package chap_04;

public class _01_If {
    public static void main(String[] args){
        //조건문 If. C언어처럼 괄호로 감싸야함
        int hour=10;
        if (hour<14) {
            System.out.println("아이스 아메리카노 +1");
            System.out.println("샷추가");
        }
        System.out.println("커피 주문 완료");

        //boolean 값은 ==true 안해도 됨
    }
}
