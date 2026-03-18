package chap_04;

public class _02_SwitchCase {
    static void main(String[] args) {
        //1등:전액
        //2등:반액
        //3등:반액
        //그 외 :안줘


        int ranking=4;
        if (ranking==1)
            System.out.println("전액 장학금");
        else if (ranking==2)
            System.out.println("반액 장학금");
        else if(ranking==3)
            System.out.println("반액 장학금");
        else
            System.out.println("안줘");
        System.out.println("조회 완료!");


        //Switch Case문을 이용
        switch(ranking){
            case 1:
                System.out.println("전액 장학금");
                break;
            case 2://break가 없으면 그냥 다음 줄 시행
            case 3:
                System.out.println("반액 장학금");
                break;
                //병합할때 case2.3:처럼 ,로 표현 가능
            default:
                System.out.println("안줘");
                break;

        }

        int grade=3;
        int price=7000;
        switch(grade){
            case 1:
                price+=1000;
            case 2:
                price+=1000;
            case 3:
                price+=1000;
                break;
        }
        System.out.println(price);

    }
    //if문을 이용(범위일때,여러조건일때)
    //swtich case문을 이용(명확한 케이스가 있는 경우
}
