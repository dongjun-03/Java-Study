package chap_01;

public class _07_TypeCasting {
    public static void main(String[] args) {
        //형변환

        int score=93+(int)98.8;//98
        System.out.println(score);
        System.out.println((float)score);
        System.out.println((double)score);
        
        float score_f=93.3F;
        System.out.println(score_f);//93.0 소숫잠 버림

        //int->long->float->double(자동 형변환)
        //double->float->long->int(수동 형변환)

        String s1=String.valueOf(93);
        s1=Integer.toString(93);
        System.out.println(s1);

        String s2=String.valueOf(98.8);
        s2=Double.toString(98.8);
        System.out.println(s2);

        //문자열을 숫자로
        int i=Integer.parseInt("93");
        System.out.println(i);
        double d=Double.parseDouble("98");
        System.out.println(d);
    }
}
