package chap_07;

import java.util.ArrayList;

public class _08_Generics {
    static void main(String[] args) {
        //제너릭(Generics)
        //데이터의 타입을 나중에 결정하도록 비워두는 기법
        //ArrayList같은 컬렉션과 함께 사용


        /*
        // 제네릭이 없다면? (아무거나 담김, 꺼낼 때마다 형변환 필요)
        ArrayList list = new ArrayList();
        list.add("Hello");
        String s = (String) list.get(0); // (String)이라고 강제로 써줘야 함

        // 제네릭을 쓰면? (타입 안전성 확보)
        ArrayList<String> list = new ArrayList<String>();
        list.add("Hello");
        String s = list.get(0); // 이미 String인 걸 아니까 그냥 꺼내면 끝!

         */

        //ArrayList<student> list =new ArrayList<>()  student라는 클래스의 객체를 넣어줌
    }
}
