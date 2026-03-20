package chap_07;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
public class _07_Quiz {
    static void main(String[] args) {
        //문제 1번(클래스와 생성자)
        //SmartPhone 클래스를 설계하세요

        /*
        class SmartPhone{
            String brand;
            String model;
            int batteryLevel;
            SmartPhone(String A,String B,int C){
                this.brand=A;
                this.model=B;
                this.batteryLevel=C;
            }
            void showStatus(){
                System.out.println("현재 폰의 정보를 출력합니다");
                System.out.println("브랜드: "+brand);
                System.out.println("모델명: "+model);
                System.out.println("배터리 잔량: "+batteryLevel);
            }
        }
        Scanner scanner=new Scanner(System.in);
        String brand ;
        brand=scanner.nextLine();
        String model;
        model=scanner.nextLine();
        int batteryLevel;
        batteryLevel=scanner.nextInt();
        SmartPhone samsung=new SmartPhone(brand,model,batteryLevel);
        samsung.showStatus();

         */

        //2번 문제(추상 클래스)
        //Animal이라는 추상 클래스를 만들고 이를 상속받는 Dog 클래스를 구현하세요
        /*abstract class Animal{
            String name;

            void name(String name){
                System.out.println("이 동물은 "+name+" 입니다.");
            }

            abstract void makeSound();


        }

        class Dog extends Animal{
            Dog(String name){this.name=name;}

            @Override
            void makeSound (){
                System.out.println("멍멍");
            }


        }


        Dog mtz=new Dog("말티즈");
        mtz.name("말티즈");
        mtz.makeSound();

         */

        //3번문제(인터페이스)
        //RemoteControl 인터페이스를 만들고 Television 클래스에 적용하세요.
        /*
        interface RemoteControl{

            void turnOn();
            void turnOff();
        }
        class Television implements RemoteControl{
            String name;
            Television (String model){this.name=model;}
            //자바에서 인터페이스의 메서드는 **자동으로 public abstract**이기 때문에, 이를 구현하는 클래스에서는 반드시 public으로 선언
            @Override
            public void turnOn(){
                System.out.println("TV를 켭니다");
            }
            @Override
            public void turnOff() {
                System.out.println("TV를 끕니다");
            }
        }

        Television samsung=new Television("24인치 TV");
        samsung.turnOff();
        samsung.turnOn();

         */

        /*
        //4번문제(제네릭)
        //무엇이든 담을 수 있는 Storage<T> 클래스를 만드세요.

        class storage<T>{
            private List<T> items=new ArrayList<>();

            void setItem(T item){
                items.add(item);
                System.out.println(item+"을 넣었어요");
            }
            void getItem(){
                String S=items.get();
                System.out.println(i+"을 꺼냈어요");
            }
        }

        storage<String> box=new storage<String>();
        storage<Integer>num=new storage<Integer>();
        box.setItem("제육");
        box.getItem("제육");


         */

        //5번문제(에외 처리)
        //사용자의 나이를 입력받아 처리하는 프로그램을 만드세요
        Scanner scanner=new Scanner(System.in);

        int age=scanner.nextInt();
        try{
            if(age<0)
                throw new IllegalArgumentException("에러발생");
            System.out.println("당신의 나이는 "+age);

        }catch (IllegalArgumentException e){
            System.out.println("나이는 음수일 수 없습니다");
        }finally{
            System.out.println("프로그램을 종료합니다");
        }



    }
}
