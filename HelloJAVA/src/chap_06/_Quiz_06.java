package chap_06;

public class _Quiz_06 {
    public static String getHiddenData(String A,int number){
        String hidden=A.substring(0,number);

        for (int i = number; i < A.length(); i++) {
            hidden+="*";
        }
        return hidden;
    }


    static void main(String[] args) {
        System.out.println("이름 : "+getHiddenData("나코딩",1));
        System.out.println("주민등록번호 : "+getHiddenData("990130-1234567",8));
        System.out.println("전화번호 : "+getHiddenData("010-1234-5678",9));

    }
}
