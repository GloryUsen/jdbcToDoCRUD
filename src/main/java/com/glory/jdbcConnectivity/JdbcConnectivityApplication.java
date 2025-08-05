package com.glory.jdbcConnectivity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

@SpringBootApplication
public class JdbcConnectivityApplication {

	public static void main(String[] args) throws Exception {

		//String connection = DriverManager.getConnection("jdbc:postgres:5432/todoList");
		//var connection = DriverManager.getConnection("jdbc:postgresql:5432/todoList");

		String url = "jdbc:postgresql://localhost:5432/jdbcTodoList";
		String postgresUsername = "postgres";
		String password = "Crunches02";

		Connection conn = DriverManager.getConnection(url, postgresUsername, password);

		String createTableSql = "create table if not exists TASK (id SERIAL primary key, name varchar)";
		Statement statementObject = conn.createStatement();
		statementObject.execute(createTableSql);


		String insertQuery = "insert into TASK (name) values ('Learn Java!')";
		statementObject.execute(insertQuery);

		String insertStatement = "insert into TASK (name) values (?)";
		PreparedStatement myOwnPreparedWord = conn.prepareStatement(insertStatement);
		myOwnPreparedWord.setString(1, "Learn Spring!");
		//myOwnPreparedWord.setString(2, "Learn Basic Java First before Spring!");
		myOwnPreparedWord.execute();
		//myOwnPreparedWord.execute();

		String updateCommand = "update TASK set name = ? where name = 'Learn Java!'";
		myOwnPreparedWord = conn.prepareStatement(updateCommand);
		myOwnPreparedWord.setString(1, "Learn Jakarta EE!");
		myOwnPreparedWord.execute();
//
//		String deleteQuery = "delete from TASK where name = 'Learn Spring!'";
//		statementObject.execute(deleteQuery);


		// Do not do this in a production DataBase with many records in it.
		String selectAllQuery = "select * from TASK ";
		var resultSet = statementObject.executeQuery(selectAllQuery);
		//boolean resultSet = statementObject.execute(selectAllQuery);

		while (resultSet.next()){
			System.out.println("To Do Item: " + resultSet.getString("name"));

		}
	}

}
