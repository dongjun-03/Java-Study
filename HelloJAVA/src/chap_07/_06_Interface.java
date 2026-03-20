package chap_07;

public class _06_Interface {
    static void main(String[] args) {
        //데이터는 가질 수 없고 오직 이런 기능이 있어야 한다는 리스트만 가진다
        //클래스는 하나만 상속받을 수 있지만 인터페이스는 여러 개 동시 구현 가능
        //예:USB 표준규격

        //C++은 다중 상속이 가능하지만 JAVA는 다중 상속 금지
        //대신 인터페이스를 활용해 여러 개 규격 사용 가능
        /*
        // 1. 인터페이스 정의 (규격/자격증)
        interface Chargeable {
            void charge(); // "충전 기능을 반드시 만들어라"라는 약속
        }

        // 2. 로봇은 기계이면서(상속), 충전도 가능함(인터페이스 구현)
        class Drone extends Machine implements Chargeable {
            Drone(String name) { this.modelName = name; }

            @Override
            void work() { System.out.println("드론이 하늘을 날며 촬영합니다."); }

            @Override
            public void charge() { System.out.println("배터리를 충전합니다."); } // 규격 준수
        }

         */
    }
}
