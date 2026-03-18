package chap_06;

public class _05_Overloading {
    public static int getPower(int number){
        return number*number;
    }
    public static int getPower(String strNumber){
        int number=Integer.parseInt(strNumber);
        return number*number;
    }


    static void main(String[] args) {
        //메소드 오버로딩--> 똑같은 getPower라도 전달되는 자료형에 따라서 메소드를 각각 호출하게 되어있다
        //1.전달값의 타입이 다르거나(전달값이 같으면 오버로딩 불가)
        //2.전달값의 갯수가 다르거나
        System.out.println(getPower(3));
        System.out.println(getPower("4"));

    }
}
