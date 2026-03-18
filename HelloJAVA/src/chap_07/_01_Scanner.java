package chap_07;
import java.util.*;// import문 추가
public class _01_Scanner {
    static void main(String[] args) {
        //Scanner 클래스의 객체 생성
        Scanner scanner=new Scanner(System.in);

        int num=scanner.nextInt();//정수형 입력받기
        System.out.println(num);

        float f=scanner.nextFloat();//실수형입력받기
        System.out.println(f);

        double d=scanner.nextDouble();//부동소수 입력받기
        System.out.println(d);


        String s=scanner.nextLine( );//한 행의 입력받기
        System.out.println(s);
    }

}

