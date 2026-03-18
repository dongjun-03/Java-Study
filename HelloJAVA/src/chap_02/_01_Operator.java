package chap_02;

public class _01_Operator {
    public static void main(String[] args ){
        //산술 연산자
        System.out.println(4+2);//6
        System.out.println(4-2);//2
        System.out.println(4*2);//8
        System.out.println(4/2);//2
        System.out.println(5/2);//2
        System.out.println(2/4);//0

        System.out.println(4%2);
        System.out.println(5%2);

        //우선 순위 연산
        System.out.println(2+2*2);//8?6?->6

        int val=10;
        System.out.println(val);//10
        System.out.println(val++);//10
        System.out.println(val);//11
    }
}
