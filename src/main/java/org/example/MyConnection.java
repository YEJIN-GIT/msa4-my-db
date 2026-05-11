package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {
    private final String DB_DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";  // MySQL JDBC Driver 설정
    private final String DB_HOST = "localhost"; // DB의 호스트
    private final String DB_PORT = "3306";   // DB의 포트
    private final String DB_NAME = "dbsample";  // DB명
    private final String DB_USER = "root";  // DB 계정
    private final String DB_PW = "msa505"; // DB 비밀번호
    // jdbc:mysql://localhost:3306/dbsample
    private final String DB_URL = String.format("jdbc:mysql://%s:%s/%s", DB_HOST, DB_PORT, DB_NAME);

    public Connection getConn() throws SQLException, ClassNotFoundException {    // 메소드에서 바로 발생할 만한 에러 객체를 적어줄 수 있다.
        // MySQL 드라이버 클래스를 로딩
        Class.forName(DB_DRIVER_CLASS);

        // DB Connection 객체 생성
//        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PW);
//        return conn;
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PW);
    }


}
