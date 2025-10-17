import static net.sf.dynamicreports.report.builder.DynamicReports.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.dynamicreports.report.constant.HorizontalTextAlignment;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;

import javax.imageio.ImageIO;

public class DynamicReport {

    public static void main(String[] args) throws DRException, IOException {
        JasperReportBuilder report = report();
        File outputFile = new File("DynamicReport.pdf");
        BufferedImage img = ImageIO.read(new File("src/main/resources/image.png"));

        // стили
        StyleBuilder boldStyle = stl.style().bold();
        StyleBuilder boldCenteredStyle = stl.style(boldStyle)
                .setHorizontalTextAlignment(HorizontalTextAlignment.CENTER);

        StyleBuilder titleStyle = stl.style()
                .bold()
                .setFontSize(20)
                .setHorizontalTextAlignment(HorizontalTextAlignment.LEFT);

        StyleBuilder columnTitleStyle = stl.style(boldCenteredStyle)
                .setBorder(stl.pen1Point())
                .setBackgroundColor(Color.cyan);

        StyleBuilder columnStyle = stl.style()
                .setBorder(stl.pen1Point());

        // для таблицы данные
        List<Map<String, ?>> data = List.of(
                Map.of("country", "Italia",   "name", "Capodanno", "date", "01/01/2021"),
                Map.of("country", "Italy",    "name", "Epiphany",  "date", "06/01/2021"),
                Map.of("country", "Moldavia", "name", "Craciun",   "date", "07/01/2021"),
                Map.of("country", "Moldavia", "name", "A doua zi de Craciun",   "date", "08/01/2021"),
                Map.of("country", "Moldavia", "name", "8 Martie",   "date", "08/03/2021"),
                Map.of("country", "Moldavia", "name", "Prima zi de Paste",   "date", "02/05/2021"),
                Map.of("country", "Moldavia", "name", "Pastele Blajinilor",   "date", "10/05/2021")
        );


        report
                .setColumnTitleStyle(columnTitleStyle)
                .title(
                        cmp.horizontalList(
                                cmp.text("Holidays").setStyle(titleStyle),
                                cmp.image(img).setFixedDimension(200, 200)

                        ).setGap(10) //отступ картинки от текста
                )
                .columns(
                        col.column("COUNTRY", "country", type.stringType()).setFixedWidth(120).setStyle(columnStyle),
                        col.column("NAME", "name", type.stringType()).setFixedWidth(250).setStyle(columnStyle),
                        col.column("DATE", "date", type.stringType()).setFixedWidth(100).setStyle(columnStyle)
                ).setColumnTitleStyle(columnTitleStyle) //тольуо для названия столбцов
                .setDataSource(new JRMapCollectionDataSource(data))
                .pageFooter(cmp.pageXofY().setStyle(boldCenteredStyle))
                .setPageMargin(margin(60));

        // PDF
        report.toPdf(new FileOutputStream(outputFile));
        System.out.println("Report done: " + outputFile.getAbsolutePath());
    }
}
