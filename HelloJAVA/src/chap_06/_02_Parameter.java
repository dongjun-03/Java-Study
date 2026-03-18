package chap_06;

public class _02_Parameter {
    public static void power(int a){//a는 파라미터,전달값,인자
        int result =a*a;
        System.out.println(a+" 의 2승은 "+result);
    }
    static void main(String[] args) {
        
        //Argument, 인수
        power(3);//3*3=9;
    }

}
