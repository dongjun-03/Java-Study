package chap_07;

public class _03_Class {
    static void main(String[] args) {
        //클래스(캡슐화)
        //구조체에 변수만 넣은 C언어와 달리 JAVA는 메서드(함수)까지 넣어서 관리한다
        //이렇게 하면 데어터 노출을 막고(정보 은닉), 객체 네부에서만 데이터를 안전하게 수정하도록 설계
        //private으로 숨기고 메서드를 통해서만 수정하게 합니다.
        // 메서드 안에서 에러처리 같은 검사를 할 수 있어 프로그램의 무결성을 지킬 수 있다

        //객체를 만드는 과정:인스턴스화(new 사용)

        // 붕어빵 틀(Class) 정의
        class FishBread {
            String cream; // 속재료 (변수)
            void eat() { System.out.println(cream + " 붕어빵을 먹습니다."); } // 먹기 (메서드)

        }

        // 실제 붕어빵(Object) 생성
        FishBread myBread = new FishBread();
        myBread.cream = "슈크림";
        myBread.eat();

        //C언어와 달리 GC(가비지 콜렉터)가 알아서 메모리 지워주므로 free불필요



    }
}
