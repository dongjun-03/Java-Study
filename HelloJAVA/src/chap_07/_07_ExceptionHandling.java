package chap_07;
import java.sql.*;
import java.util.ArrayList;


public class _07_ExceptionHandling {
    static void main(String[] args) {
        //예외처리
        //자바는 프로그램 실행중에 발생하는 문제를 객체로 취급해서 던짐
        //예외처리를 안하면 코드 문제가 아닌 네트워크나 서버 문제로 실패가 나면
        //프로그램이 꺼지지만 예외 처리로 안내문구를 통해 계속 유지 가능


        /*1. 정상적인 경우 (오류 없을 때)
        try: 처음부터 끝까지 모든 코드가 실행됩니다.

        catch: 실행되지 않고 그냥 건너뜁니다.

        finally: 마지막에 실행됩니다.

        2. 오류가 발생한 경우
        try: 코드가 실행되다가 오류가 발생한 줄에서 즉시 중단됩니다. (그 밑에 남은 코드는 실행 안 됨!)

        catch: 중단된 즉시 catch 블록으로 점프해서 에러 처리 코드가 실행됩니다.

        finally: 에러 처리가 끝나면 마지막에 실행됩니다.

        //finally를 쓰면 함수가 종료되도 무조건 실행하게 되므로 DB에서는 안전하게 접속 종료 가능

         */
        /*
        try {
            // 1. 시도해볼 코드 (예: DB 연결, 파일 열기)
            System.out.println("DB에 연결을 시도합니다...");
        } catch (SQLException e) {
            // 2. 만약 에러(SQL 예외)가 발생하면 여기서 해결!
            System.out.println("비밀번호가 틀렸거나 서버가 꺼져있습니다: " + e.getMessage());
        } finally {
            // 3. 에러가 나든 안 나든 "무조건" 실행 (예: 연결 끊기)
            System.out.println("DB 연결 시도를 마칩니다.");
        }

         */

        //throws:호출한 쪽에서 처리하게 하고 싶을 때
    }
}
