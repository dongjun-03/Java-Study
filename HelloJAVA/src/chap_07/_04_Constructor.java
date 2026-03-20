package chap_07;

public class _04_Constructor {
    static void main(String[] args) {
        //생성자 개념
        class FishBread {
            String cream;

            // 생성자: 클래스 이름과 똑같이 생겼고 반환 타입이 없음
            FishBread(String input) {
                this.cream = input;
            }
        }

        FishBread bread1 = new FishBread("팥"); // 생성과 동시에 "팥"으로 세팅!
        System.out.println(bread1.cream);//팥 출력
    }
}
