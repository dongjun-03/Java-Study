package chap_06;

public class _06_WhenToUse {


    static void main(String[] args) {
        //메소드가 필요한 이유

        //2의 2승 구하기
        int result=1;
        for (int i = 0; i <2 ; i++) {
            result*=2;
        }
        System.out.println(result);
        //3의 3승 구하기
        result=1;
        for (int i = 0; i <3 ; i++) {
            result*=3;
        }
        System.out.println(result);//3*3*3=27

        //같은 방법인데 값만 다르면(파라미터가 다르면)메소드 한번으로 편하게 가능
    }
}
