# Java Lab Programs (25CSE0202)

Each lab program is in its own topic folder and can be compiled and run independently. The Java source filenames and public class names are unchanged.

| Lab | Program | Topic folder |
|---|---|---|
| 01-03 | `Lab01_03_Collections.java` | `Lab 01-03 - Collections Record Manager` |
| 04-06 | `Lab04_06_Threads.java` | `Lab 04-06 - Thread and Runnable` |
| 07-09 | `Lab07_09_ThreadControl.java` | `Lab 07-09 - Thread Control` |
| 10-12 | `Lab10_12_ThreadLifecycle.java` | `Lab 10-12 - Thread Lifecycle` |
| 13-15 | `Lab13_15_Synchronization.java` | `Lab 13-15 - Race Condition and Synchronization` |
| 16-18 | `Lab16_18_SynchronizedBlock.java` | `Lab 16-18 - Synchronized Block` |
| 19-21 | `Lab19_21_ProducerConsumer.java` | `Lab 19-21 - Producer Consumer` |
| 22-24 | `Lab22_24_ExecutorService.java` | `Lab 22-24 - ExecutorService and Thread Pool` |
| 25-27 | `Lab25_27_CallableFuture.java` | `Lab 25-27 - Callable Future and ScheduledExecutorService` |
| 28-30 | `Lab28_30_JDBCConnection.java` | `Lab 28-30 - JDBC Connection` |
| 31-33 | `Lab31_33_JDBCOperations.java` | `Lab 31-33 - JDBC Query and Update` |
| 34-36 | `Lab34_36_PreparedStatement.java` | `Lab 34-36 - PreparedStatement` |
| 37-39 | `Lab37_39_JDBCCRUD.java` | `Lab 37-39 - JDBC CRUD Application` |
| 40-42 | `Lab40_42_ResultSetMapping.java` | `Lab 40-42 - ResultSet and Object Mapping` |
| 43-46 | `Lab43_46_DatabaseMetadata.java` | `Lab 43-46 - Database Metadata` |
| 47-49 | `Lab47_49_TransactionManagement.java` | `Lab 47-49 - Transaction Management` |
| 50-51 | `Lab50_51_LambdaExpressions.java` | `Lab 50-51 - Lambda Expressions and Functional Interfaces` |
| 52-55 | `Lab52_55_StreamAPI.java` | `Lab 52-55 - Stream API` |
| 56-57 | `Lab56_57_Collectors.java` | `Lab 56-57 - Collectors and Stream Analytics` |
| 58-60 | `Lab58_60_GenericsFileHandling.java` | `Lab 58-60 - Generics and File Handling` |

## Compile and run

Run commands from the topic folder. Keep compiled output in that lab's `bin` subfolder:

```bat
cd "Lab 52-55 - Stream API"
if not exist bin mkdir bin
javac -d bin Lab52_55_StreamAPI.java
java -cp bin Lab52_55_StreamAPI
```

For a JDBC program, put MySQL Connector/J (`mysql-connector-j.jar`) in the JAVA root folder, then compile and run from the corresponding lab folder. For example:

```bat
cd "Lab 28-30 - JDBC Connection"
if not exist bin mkdir bin
javac -cp "..\mysql-connector-j.jar" -d bin Lab28_30_JDBCConnection.java
java -cp "bin;..\mysql-connector-j.jar" Lab28_30_JDBCConnection
```

## MySQL setup

`JDBC_Setup.sql` is kept in the JAVA root as a shared resource. Import it into MySQL before running database labs. Install MySQL and MySQL Connector/J, then set credentials without storing them in source:

```bat
set MYSQL_USER=your_username
set MYSQL_PASSWORD=your_password
```

The database URL is `jdbc:mysql://localhost:3306/java_lab`. The default username is `root` and the default password is empty. Supply both environment variables for a protected account.

The file-handling lab reads and writes `students.csv` relative to its working directory. Run it from `Lab 58-60 - Generics and File Handling`; it creates the input file if it is missing.
