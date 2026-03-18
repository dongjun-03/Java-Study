package chap_03;

public class _02_String2 {
    static void main(String[] args) {
        String s="I like Java and Python and C.";

        //문자열 변환
        System.out.println(s.replace("and",","));//"and"를 ","로 변환
        System.out.println(s.substring(7));//인덱스 기준 7부터 시작 이거는 println이라 s변수에
                                                    //반영은 안되고 출력만 될거임
        System.out.println(s.substring(s.indexOf("Java")));//"Java"부터 잘라서 출력
        System.out.println(s.substring(s.indexOf("Java"),s.indexOf(".")));//시작 Java부터 출력하지만 마지막은 .포함안함

        //공백 제거
        s="   I love Java.      ";
        System.out.println(s);
        System.out.println(s.trim());//불필요한 공백(앞뒤)제거

        //문자열 결합
        String s1="Java";
        String s2="Python";
        System.out.println(s1+s2);//JavaPython
        System.out.println(s1+","+s2);//Java,Python
        System.out.println(s1+2+s2);//"Java2Python
        System.out.println(s1.concat(",").concat(s2));//java,Python 굳이써야하나?
    }
}
