package chap_05;

public class _02_ArrayLoop {
    static void main(String[] args) {
        //배열의 순회
        String[] coffees={"아메리카노","카페모카","라떼","카푸치노"};

        for (int i=0;i<4;i++){
            System.out.println(coffees[i]);
        }

        //배열의 길이를 활용한 순회
        for (int j=0;j<coffees.length;j++){
            System.out.println(coffees[j]);
        }
        //enhanced for (for-each)반복문
        for (String coffee:coffees){//순회할 배열 콜론 뒤에 적어라
            System.out.println(coffee);
        }
    }
}
