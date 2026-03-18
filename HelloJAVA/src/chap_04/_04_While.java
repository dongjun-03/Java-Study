package chap_04;

public class _04_While {
    static void main(String[] args) {
        //반복문 While
        int distance=25;
        int move=0;//현재 이동거리
        while (move<distance){//현재 이동 거리가 전체보다 작다는 조건이 참이면 실행
            System.out.println("발차기를 계속 합니다");
            System.out.println("현재이동 거리: "+move);
            move+=3;}
        System.out.println("도착하였습니다");
    }
}
