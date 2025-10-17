package JRMapCollectionDataSource;
import Item.Item;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapCollectionDataSource {

    public static void mapCollection(){

        try {
            FileInputStream file = new FileInputStream("src/main/resources/FirstJasperReport.jasper");

            BufferedInputStream bufferedInputStream = new BufferedInputStream(file);


            Item holiday = new Item();

            holiday.setName("Capodanno");
            holiday.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
            holiday.setCountry("Italia");

            Item holiday2 = new Item();

            holiday2.setName("Anul Nou");
            holiday2.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
            holiday2.setCountry("Moldavia");


            List<Item> holidayList = new ArrayList<>();

            holidayList.add(holiday);
            holidayList.add(holiday2);



            List<Map<String,?>> maps = new ArrayList<Map<String,?>>();

            for(Item item : holidayList){
                Map<String,Object> map = new HashMap<String, Object>();

                map.put("NAME", item.getNAME());
                map.put("COUNTRY", item.getCOUNTRY());
                map.put("DATE", item.getDATE());

                maps.add(map);

            }

            JRMapCollectionDataSource dataSource = new JRMapCollectionDataSource(maps);

            JasperReport jasperReport = (JasperReport)  JRLoader.loadObject(bufferedInputStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);

            JasperViewer.viewReport(jasperPrint, false);

            System.out.println("Loading...");
        } catch (Exception e){
            System.out.println("Mistake: "+e);
        }
    }



    public static void main(String[] args) {
        try {
            FileInputStream file = new FileInputStream("src/main/resources/FirstJasperReport.jasper");

            BufferedInputStream bufferedInputStream = new BufferedInputStream(file);


            Item holiday = new Item();

            holiday.setName("Capodanno");
            holiday.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
            holiday.setCountry("Italia");

            Item holiday2 = new Item();

            holiday2.setName("Anul Nou");
            holiday2.setDate(new java.text.SimpleDateFormat("dd/MM/yyyy").parse("01/01/2021"));
            holiday2.setCountry("Moldavia");


            List<Item> holidayList = new ArrayList<>();

            holidayList.add(holiday);
            holidayList.add(holiday2);



            List<Map<String,?>> maps = new ArrayList<Map<String,?>>();

            for(Item item : holidayList){
                Map<String,Object> map = new HashMap<String, Object>();

                map.put("NAME", item.getNAME());
                map.put("COUNTRY", item.getCOUNTRY());
                map.put("DATE", item.getDATE());

                maps.add(map);

            }

            JRMapCollectionDataSource dataSource = new JRMapCollectionDataSource(maps);

            JasperReport jasperReport = (JasperReport)  JRLoader.loadObject(bufferedInputStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);

            JasperViewer.viewReport(jasperPrint, false);

            System.out.println("Loading...");
        } catch (Exception e){
            System.out.println("Mistake: "+e);
        }
    }
}
