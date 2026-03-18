package chap_06;

public class _04_ParameterAndReturn {
    public static int getPower(int number){

        return number*number;
    }

    static void main(String[] args) {
        //전달값과 반환값이 있는 메소드

        int retVal= getPower(2);
        System.out.println(retVal);
    }
}
