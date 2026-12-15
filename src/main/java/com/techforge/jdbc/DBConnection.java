package com.techforge.jdbc;
import java.io.InputStream;
import java.sql.*;

import java.sql.Connection;
import java.util.Properties;
/** Loads connection settings and creates JDBC connections. */
public final class DBConnection {
 private static final Properties P=new Properties();
 static {
  try(InputStream in=DBConnection.class.getClassLoader().getResourceAsStream("db.properties")){
   if(in==null) throw new IllegalStateException("db.properties not found");
   P.load(in);
  } catch(Exception e){throw new ExceptionInInitializerError(e);}
 }
 private DBConnection(){}
 public static Connection getConnection() throws SQLException {
  return DriverManager.getConnection(P.getProperty("db.url"),P.getProperty("db.username"),P.getProperty("db.password"));
 }
}