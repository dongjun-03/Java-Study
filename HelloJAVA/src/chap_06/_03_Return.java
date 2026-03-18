package chap_06;

public class _03_Return {
    //호텔 전화번호
    public static String getPhoneNumber(){
        String phoneNumber="02-1234-5678";
        return phoneNumber;
    }
    //호텔 주소
    public static String getAddress(){
        return "서울시 강남구";
    }
    //호텔 액티비티

    public static void main(String[] args) {
        //방향값 리턴
        String phoneNumber=getPhoneNumber();
        System.out.println(phoneNumber);
        String address=getAddress();
        System.out.println(getAddress());
    }
}
