
import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Scanner;
import static JRMapCollectionDataSource.MapCollectionDataSource.mapCollection;
import static JRBeanCollectionDataSource.BeanCollectionDataSource.BeanCollection;
import static JRResultSetDataSource.ResultSetDataSource.resultSet;


public class Main {
     public static void main(String[] args) throws JRException, IOException, ParseException, SQLException, ClassNotFoundException {
         Scanner sc = new Scanner(System.in);
         System.out.println("Choose method for create report: ");
         System.out.println("1.BeanCollectionDataSource");
         System.out.println("2.MapCollectionDataSource");
         System.out.println("3.ResultSetDataSource");
         int n = sc.nextInt();

         switch (n){
             case 1 : BeanCollection();
             break;
             case 2 : mapCollection();
             break;
             case 3 : resultSet();
             break;
             default: System.out.println("Choose method!");
         }


     }



}