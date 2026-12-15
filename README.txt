ONLINE EXAMINATION SYSTEM - SETUP (ECLIPSE + TOMCAT 9 + MYSQL)

1. Install JDK 8 or later, Eclipse IDE for Enterprise Java and Web Developers, Apache Tomcat 9, and MySQL.
2. Open MySQL Workbench or command line and execute database.sql.
3. Open src/main/java/com/exam/DBUtil.java and replace YOUR_MYSQL_PASSWORD with your MySQL root password.
4. In Eclipse: File > Import > Maven > Existing Maven Projects. Select this project folder.
5. Right-click project > Maven > Update Project.
6. Add Apache Tomcat 9 in Eclipse Servers (Window > Show View > Servers), then add this project to Tomcat.
7. Run the project on server and open:
   http://localhost:8080/OnlineExaminationSystem/

ADMIN LOGIN:
Username: admin
Password: admin123

STUDENT:
Register a new student, log in, take the exam and view the score.

MANAGE QUESTIONS:
Log in as admin, open Manage Questions, and add/delete questions.

NOTES:
- This starter project uses Tomcat 9 (javax.servlet). Do not use Tomcat 10/11 without changing imports to jakarta.servlet.
- Passwords are stored as plain text for this classroom mini-project only. For a real deployment, hash passwords and add CSRF protection, input validation, and stronger session security.
- Update is supported by the servlet endpoint, while the included page currently exposes Add and Delete controls. An edit form can be added if your instructor requires visible update controls.
