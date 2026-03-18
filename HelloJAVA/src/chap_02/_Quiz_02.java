package chap_02;

public class _Quiz_02 {
    static void main(String[] args) {
        int height=115;
        String availiable=(height>=120)?"가능":"불가능";
        System.out.println("키가 "+height +" 이므로 탑승 "+availiable+"합니다");

        int height2=121;
        availiable=(height2>=120)?"가능":"불가능";
        System.out.println("키가 "+height2 +" 이므로 탑승 "+availiable+"합니다");

    }
}
