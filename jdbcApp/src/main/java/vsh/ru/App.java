package vsh.ru;

import java.sql.*;
import java.util.Scanner;

/**
 * JDBC Lessons
 * author: Vladislav Sheynin
 */
public class App {
    private final static String jdbcURL = "jdbc:postgresql://localhost/postgres";
    private final static String jdbcUser = "postgres";
    private final static String jdbcPassword = "password";
    private final static String createTablesSQL = "CREATE TABLE IF NOT EXISTS PUBLIC.fishermans (" + "id INT NOT NULL," + "name VARCHAR(50) NOT NULL," + "experience INT NOT NULL," + "age INT NOT NULL," + "PRIMARY KEY (id));";
    private final static String addDataToTableSQL = "INSERT INTO fishermans VALUES (1,'Vladislav',15,51), (2,'Alexey',1,36),(3,'Andrey',35,41) ;";
    private static Connection conn;
    private static Statement statement;

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        final String stringForInjectionTest = "ey'; DROP TABLE fishermans;COMMIT;SELECT 'инъекция ";
        try {
            conn = connectPostgres();
        } catch (SQLException e) {
            System.out.println("Соединение не может быть установлено");
            return;
        }
        statement = conn.createStatement();
        createTables(createTablesSQL);
        addDataToTable(addDataToTableSQL);
        getDataBaseStructureInfo();

        //test injection
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nЧто делаем:\nТест на инъекцию стандартным Statement-ом (1)\nТест на инъекцию через PreparedStatement(2)\n: ");
        int check = scanner.nextInt();
        scanner.close();
        switch (check) {
            case 1: {
                ResultSet resultSet = getDataFromTableByFishermanName("fishermans", stringForInjectionTest);
                if (resultSet != null) {
                    showResultSetData(resultSet);
                    getDataBaseStructureInfo();
                } else {
                    System.out.println("No resultSet");
                }
                break;
            }
            case 2: {
                String preparedStatementSQL = "SELECT * FROM fishermans WHERE name like ?";
                PreparedStatement preparedStatement = conn.prepareStatement(preparedStatementSQL);
                preparedStatement.setString(1, stringForInjectionTest);
                boolean result = preparedStatement.execute();
                if (result) {
                    ResultSet rs = preparedStatement.getResultSet();
                    System.out.println("Фактический запрос: " + preparedStatement);
                    showResultSetData(rs);
                }
                preparedStatement.close();
                getDataBaseStructureInfo();
                break;
            }
            default:
                System.out.println("неправильный выбор");
        }
        statement.close();
        conn.close();
    }

    /**
     * Возвращает таблицы из базы данных postgres схемы public
     * author: Vladislav Sheynin
     */
    public static void getDataBaseStructureInfo() throws SQLException {
        DatabaseMetaData metaData = conn.getMetaData();
        ResultSet result = metaData.getTables("postgres", "public", "%", new String[]{"TABLE"});
        System.out.println("Существующие на данный момент таблицы:");
        while (result.next()) {
            System.out.println(result.getString(2) + "." + result.getString(3));
        }
    }

    /**
     * Подключение к базе данных
     * author: Vladislav Sheynin
     */
    public static Connection connectPostgres() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(jdbcURL, jdbcUser, jdbcPassword);
    }

    /**
     * Создает базу, на основе скрипта, с использованиием Statement
     * author: Vladislav Sheynin
     */
    public static void createTables(String sql) throws SQLException {
        statement.executeUpdate(sql);
    }

    /**
     * Добавляет данные в таблицу с помощью скрипта
     * author: Vladislav Sheynin
     */
    public static void addDataToTable(String sql) {
        try {
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("SQL-скрипт: " + sql + "  - не выполнен\n");
        }
    }

    /**
     * Возвращает ResultSet по запросу к соответствующей таблице (попытка инъекции)
     * author: Vladislav Sheynin
     */
    public static ResultSet getDataFromTableByFishermanName(String table, String name) throws SQLException {
        String requestSQL = "SELECT * FROM " + table + " WHERE name like '%" + name + "'";
        System.out.println(requestSQL);
        boolean hasResult = statement.execute(requestSQL);
        if (hasResult) return statement.getResultSet();
        else return null;
    }

    /**
     * Отображает на консоль данные из ResultSet-а
     * author: Vladislav Sheynin
     */
    public static void showResultSetData(ResultSet resultSet) throws SQLException {
        System.out.println("\nРезультаты SQL-запроса к базе:");
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String name = resultSet.getString("name");
            int experience = resultSet.getInt("experience");
            int age = resultSet.getInt("age");
            System.out.println("ID: " + id + ", Имя: " + name + ",Опыт: " + experience + ",Возраст: " + age);
        }
    }

}
