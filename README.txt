Java Lab Solutions (Weeks 1–12)

How to compile/run (JDK 8+):
- Navigate into a WeekXX folder, then compile a file, e.g.:
  javac BinarySearch.java
  java BinarySearch

Week08 package demos:
- For UseUserPackage.java and protecteddemo, compile from Week08 directory:
  javac pkgdemo/com/example/util/Greeter.java UseUserPackage.java
  java UseUserPackage
- Protected members demo:
  javac protecteddemo/a/Base.java protecteddemo/b/Sub.java
  java protecteddemo.b.Sub

Week11 applets:
- Applets are deprecated in modern JVMs/browsers. If your environment supports it, you can run with appletviewer:
  appletviewer KeyboardApplet.java
  appletviewer MouseApplet.java
- Otherwise, treat them as reference code.

Week12 JDBC (MySQL):
- Ensure MySQL is running and the connector JAR is on classpath.
- Create table:
  CREATE DATABASE testdb;
  USE testdb;
  CREATE TABLE students(id INT PRIMARY KEY, name VARCHAR(100), age INT);
- Update JDBC URL/user/pass in the code.
- Compile and run with the MySQL Connector/J on the classpath:
  javac JdbcInsert.java
  java -cp .:mysql-connector-j.jar JdbcInsert
