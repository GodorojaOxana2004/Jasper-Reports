package JRResultSetDataSource;

import net.sf.jasperreports.engine.*;

import java.sql.*;

public class ResultSetDataSource {

    public static void resultSet() throws SQLException, JRException, ClassNotFoundException {

            //драйвер H2
            Class.forName("org.h2.Driver");


            Connection connection = DriverManager.getConnection(
                    "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1", "sa", "");

            Statement stm = connection.createStatement();


            stm.execute("CREATE TABLE holydays (" +
                    "COUNTRY VARCHAR(100), " +
                    "DATE VARCHAR(100), " +
                    "NAME VARCHAR(100))");


            stm.executeUpdate("INSERT INTO holydays VALUES " +
                    "('Italia', '01/01/2021', 'Capodanno'), " +
                    "('Italia','06/01/2021','Epifania'), " +
                    "('Moldavia','01/01/2021','Anul Nou')");

            ResultSet resultSet = stm.executeQuery("SELECT * FROM holydays");


            JRResultSetDataSource dataSource = new JRResultSetDataSource(resultSet);


            String jasperFile = "src/main/resources/FirstJasperReport.jasper";

            // Заполн отчёт
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperFile, null, dataSource);

            //Экспорт в PDF
            JasperExportManager.exportReportToPdfFile(jasperPrint, "holiday_report.pdf");

            System.out.println("Report done");

            connection.close();
        }



    public static void main(String[] args) throws SQLException, JRException, ClassNotFoundException {

        //драйвер H2
        Class.forName("org.h2.Driver");


        Connection connection = DriverManager.getConnection(
                "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1", "sa", "");

        Statement stm = connection.createStatement();


        stm.execute("CREATE TABLE holydays (" +
                "COUNTRY VARCHAR(100), " +
                "DATE VARCHAR(100), " +
                "NAME VARCHAR(100))");


        stm.executeUpdate("INSERT INTO holydays VALUES " +
                "('Italia', '01/01/2021', 'Capodanno'), " +
                "('Italia','06/01/2021','Epifania'), " +
                "('Moldavia','01/01/2021','Anul Nou')");

        ResultSet resultSet = stm.executeQuery("SELECT * FROM holydays");


        JRResultSetDataSource dataSource = new JRResultSetDataSource(resultSet);


        String jasperFile = "src/main/resources/FirstJasperReport.jasper";

        // Заполн отчёт
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperFile, null, dataSource);

        //Экспорт в PDF
        JasperExportManager.exportReportToPdfFile(jasperPrint, "holiday_report.pdf");

        System.out.println("Report done");

        connection.close();
    }
}
