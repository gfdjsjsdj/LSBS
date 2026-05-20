# 🚀 Running LSBS in IntelliJ IDEA

I have configured the project to be easily runnable via **Maven Jetty Plugin**. This avoids the need for manual Tomcat installation and configuration within IntelliJ.

## 1. Prerequisites
- **Java JDK**: 11 or higher (Required for Jetty 10).
- **MySQL Server**: Running on `localhost:3306`.
- **IntelliJ IDEA**: Any version (Community or Ultimate).

## 2. Database Setup
Before running, you must import the database schema:
1. Open your MySQL client (MySQL Workbench, XAMPP, or Terminal).
2. Execute the script located at: `db_schema.sql` in the project root.
3. This will create the `lsbs_db` database and initial tables/data.
4. **Note**: If your MySQL password is not empty, update it in:
   `src/main/java/com/lsbs/constants/AppConstants.java` (Line 10).

## 3. How to Run
I have added a pre-configured **Run Configuration** to the project.
1. Look at the top-right toolbar in IntelliJ (next to the green play button).
2. You should see a dropdown with **"Run LSBS"**.
3. Select it and click the **Run (Play)** button.
4. Wait for the console to say: `Started Jetty Server on port 8888`.
5. Open your browser and go to: `http://localhost:8888`

## 4. Troubleshooting
- **Port 8888 already in use**: If you get an error that the port is taken, you can change it in `pom.xml` (Line 91).
- **Maven Dependencies**: If you see red code, right-click `pom.xml` and select **Maven > Reload Project**.
- **Java Version**: If you are using Java 8, please upgrade to Java 11 or 17, as Jetty 10 requires it.

---
*Created by Antigravity*
