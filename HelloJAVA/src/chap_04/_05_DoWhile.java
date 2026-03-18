package chap_04;

public class _05_DoWhile {
    static void main(String[] args) {
        int distance=25;//전체 거리
        int move=0;//현재 이동 거리
        int height=2;//키가 2미터
        while(move+height<distance){
            System.out.println("발차기를 계속 합니다");
            System.out.println("현재 이동 거리: "+move);
            move+=3;

        }
        System.out.println("반복문 #1");
        move=0;
        height=25;//키가 25m
        while(move+height<distance){//처음부터 거짓이라 아예 실행  안됨
            System.out.println("발차기를 계속 합니다");
            System.out.println("현재 이동 거리: "+move);
            move+=3;

        }
        System.out.println("도착했습니다");
        System.out.println("반복문 #2");
        //do while 조건문
        do{//한번 실행하고 조건 판단(최소 한번은 무조건 실행한다
            System.out.println("발차기를 계속 합니다");
            System.out.println("현재 이동 거리: "+move);
            move+=3;
        }while(move+height<distance);
    }
}
