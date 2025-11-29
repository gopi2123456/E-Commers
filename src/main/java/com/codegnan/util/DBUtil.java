package com.codegnan.util;


	import java.sql.Connection;
	import java.sql.DriverManager;

	public class DBUtil {

	    private static final String URL = "jdbc:mysql://localhost:3306/product";
	    private static final String USER = "root";
	    private static final String PASS = "root";

	    static {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }

	    public static Connection getConnection() throws java.sql.SQLException {
	        return DriverManager.getConnection(URL, USER, PASS);
	    }
	}
