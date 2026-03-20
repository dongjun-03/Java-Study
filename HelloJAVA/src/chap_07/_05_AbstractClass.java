package chap_07;

public class _05_AbstractClass {
    static void main(String[] args) {
        //추상 클래스: 스스로 객체를 만들 수 없는 클래스
        //추상 메서드:몸통({})이 없고 선언부만 있는 함수
        //상속 강제:클래스를 상속받는 자식은 반드시 추상 메서드를 구현해야 컴파일 가능
        //예:동물은 추상 클래스 강아지는 구체적인 클래스

        // 1. 추상 클래스 정의 (미완성 설계도)
        abstract class Machine {
            String modelName;

            // 공통 기능 (모든 기계는 전원을 켜는 방식이 같다고 가정)
            void powerOn() {
                System.out.println(modelName + "의 전원을 켭니다.");
            }

            // 추상 메서드 (전원을 켜고 '무슨 일을 할지'는 기계마다 다르니까 비워둠)
            abstract void work();
        }

            // 2. 실제 클래스 (설계도 완성)
        class Robot extends Machine {
            Robot(String name) { this.modelName = name; }

            @Override
            void work() {
                System.out.println("로봇이 팔을 움직여 물건을 옮깁니다."); // 부모가 비워둔 걸 채움
            }
        }

        //이걸 왜 쓰냐?
        //1.정체불명의 객체 만드는것을 원천 차단
        //2.함수를 비워둠으로써 구현을 안할 가능성을 차단(구현 안하면 경고발생)

        //@Override:덮어쓰기. 부모가 물려준 함수에 내 맘대로 내용물만 교체
        //오타가 날 때 자바가 경고해줌

        //extends와 implements
        //extends:상속. 단 하나만 상속 가능
        //implements:구현. 여러 개 동시 구현 가능.자격증과 비슷

    }
}
