package com.example.demo.lombok;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.sql.DriverManager;

@SpringBootApplication
public class DemoLombokApplication {
	public static void main(String[] args) throws Exception {
		SpringApplication.run(DemoLombokApplication.class, args);

		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String dbid = "c##sisait";
		String password = "sisait1234";

		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection connection =
				DriverManager.getConnection(url, dbid, password);

		PreparedStatement preparedStatement =
				connection.prepareStatement("SELECT * FROM member");

		ResultSet resultSet = preparedStatement.executeQuery();


		while (resultSet.next()) {
			System.out.println(resultSet.getLong("id"));
			System.out.println(resultSet.getString("name"));
		}

		resultSet.close();
		preparedStatement.close();
		connection.close();
	}
}
