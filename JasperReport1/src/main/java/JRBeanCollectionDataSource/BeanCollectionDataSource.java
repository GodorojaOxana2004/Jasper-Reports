package JRBeanCollectionDataSource;

import Item.Item;
import JRMapCollectionDataSource.MapCollectionDataSource;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import java.io.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class BeanCollectionDataSource {

        public static void BeanCollection() throws JRException, IOException, ParseException {


                String inputFilePath = "src/main/resources/FirstJasperReport.jasper";

                File inputFile = new File(inputFilePath);
                String reportDirectory = inputFile.getParent();
                String outputFile = reportDirectory + File.separator + "HolidayReport.pdf";

                List<Item> listitems = new ArrayList<Item>();
                Item holiday = new Item();


                holiday.setName("Capodanno");
                holiday.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
                holiday.setCountry("Italia");

                Item holiday2 = new Item();

                holiday2.setName("Anul Nou");
                holiday2.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
                holiday2.setCountry("Moldavia");

                listitems.add(holiday);
                listitems.add(holiday2);

                JRBeanCollectionDataSource itemsJRBean = new JRBeanCollectionDataSource(listitems);
                Map<String, Object> parameters = new HashMap<String, Object>();
                parameters.put("FirstJasperReport", itemsJRBean);


                String absolutePath = "src/main/resources/FirstJasperReport.jrxml";
                JasperReport report = JasperCompileManager.compileReport(absolutePath );
                JasperPrint jasperPrint = JasperFillManager.fillReport(report, parameters, itemsJRBean);

                OutputStream outputStream = new FileOutputStream(new File(outputFile));
                JasperExportManager.exportReportToPdfStream(jasperPrint, outputStream);
                outputStream.close();

                System.out.println("File Generated");


        }






    public static void main(String[] args) throws JRException, IOException, ParseException {

            String inputFilePath = "src/main/resources/FirstJasperReport.jasper";

            File inputFile = new File(inputFilePath);
            String reportDirectory = inputFile.getParent();
            String outputFile = reportDirectory + File.separator + "HolidayReport.pdf";

            List<Item> listitems = new ArrayList<Item>();
            Item holiday = new Item();


            holiday.setName("Capodanno");
            holiday.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
            holiday.setCountry("Italia");

            Item holiday2 = new Item();

            holiday2.setName("Anul Nou");
            holiday2.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
            holiday2.setCountry("Moldavia");

            listitems.add(holiday);
            listitems.add(holiday2);

            JRBeanCollectionDataSource itemsJRBean = new JRBeanCollectionDataSource(listitems);
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("FirstJasperReport", itemsJRBean);


            String absolutePath = "src/main/resources/FirstJasperReport.jrxml";
            JasperReport report = JasperCompileManager.compileReport(absolutePath );
            JasperPrint jasperPrint = JasperFillManager.fillReport(report, parameters, itemsJRBean);

            OutputStream outputStream = new FileOutputStream(new File(outputFile));
            JasperExportManager.exportReportToPdfStream(jasperPrint, outputStream);
            outputStream.close();

            System.out.println("File Generated");

    }



}