package chap_03;

import java.sql.SQLOutput;

public class _03_StringCompare {
    static void main(String[] args) {
        //문자열 비교
        String s1="Java";
        String s2="Python";

        System.out.println(s1.equals("Java"));//문자열 내용이 같으면 true
        System.out.println(s2.equalsIgnoreCase("python"));//대소문자 신경안쓰고 내용만 봄

        //문자열 비교 심화
        s1="1234";//벽에 붙은 메모지의 비밀번호 정보(참조)
        s2="1234";
        System.out.println(s1.equals(s2));//true(내용)
        System.out.println(s1==s2);//true(참조)->메모지 한개에서 참조한거니까

        s1=new String("1234");//메모지 새로 생성,내용은 1234로 같다
        s2=new String("1234");//메모지 새로 생성, 메모지가 달라버림
        System.out.println(s1.equals(s2));//true
        System.out.println(s1==s2);//false->메모지가 다르니까
    }
}
