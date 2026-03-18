package chap_05;

public class _01_Array {
    static void main(String[] args) {
        //배열: 같은 자료형을 저장하는 연속적인 저장소
        String coffeeRoss="아메리카노";
        String coffeeReachel="카페모카";
        String coffeeChandler="라떼";
/*
        //배열 선언 첫 번째 방법
        String[] coffees=new String[4];

        //배열 선언 두 번째 방법
        coffees[0]="아메리카노";
        System.out.println(coffees[0]);
        */

        //세 번째 방법
        //String[] coffees= new String[] {"아메리카노","카페모카","라떼","카푸치노"};

        //네 번째 방법
        String[] coffees={"아메리카노","카페모카","라뗴","카푸치노"};

        int [] i=new int[3];
        i[0]=1;
        i[2]=3;

        int [] num=new int []{1,2,3,4};

    }
}
