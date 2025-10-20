package net.sf.dynamicreports.examples.crosstab;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

import net.sf.dynamicreports.report.builder.crosstab.*;
import net.sf.dynamicreports.report.constant.Calculation;
import net.sf.dynamicreports.report.constant.HorizontalAlignment;
import net.sf.dynamicreports.report.constant.VerticalAlignment;
import net.sf.dynamicreports.report.datasource.DRDataSource;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.jasperreports.engine.JRDataSource;

public class CrosstabReport {

    public CrosstabReport() {
        build();
    }

    private void build() {
        //  для ячеек - без padding для экономии места
        StyleBuilder cellStyle = stl.style()
                .setHorizontalAlignment(HorizontalAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setFontSize(8)
                .setPadding(0);

        // Стиль для заголовков
        StyleBuilder headerStyle = stl.style()
                .setHorizontalAlignment(HorizontalAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setFontSize(8)
                .setPadding(0)
                .bold();


        CrosstabRowGroupBuilder<String> rowGroup = ctab.rowGroup("country", String.class)
                .setHeaderStyle(headerStyle)
                .setHeaderWidth(60)
                .setTotalHeaderHeight(35);


        CrosstabColumnGroupBuilder<String> columnGroup = ctab.columnGroup("month", String.class)
                .setHeaderStyle(headerStyle)
                .setHeaderHeight(35)
                .setTotalHeader("Total")
                .setTotalHeaderWidth(40);


        CrosstabMeasureBuilder<Object> measure = ctab.measure(" ", "count", Integer.class, Calculation.SUM)
                .setStyle(cellStyle);


        CrosstabBuilder crosstab = ctab.crosstab()
                .headerCell(cmp.text("").setStyle(headerStyle))
                .setCellWidth(40)
                .setCellHeight(35)
                .rowGroups(rowGroup)
                .columnGroups(columnGroup)
                .measures(measure);

        try {
            report()
                    .title(
                            cmp.text("Holidays")
                                    .setStyle(stl.style()
                                            .bold()
                                            .setHorizontalAlignment(HorizontalAlignment.LEFT)
                                            .setFontSize(14))
                                    .setHeight(30)
                    )
                    .summary(crosstab)
                    .setDataSource(createDataSource())
                    .show();
        } catch (DRException e) {
            e.printStackTrace();
        }
    }

    private JRDataSource createDataSource() {
        DRDataSource dataSource = new DRDataSource("country", "month", "count");

        String[] italiaDates = {
                "01/01/2021","06/01/2021","04/04/2021","05/04/2021","25/04/2021",
                "01/05/2021","02/06/2021","15/08/2021","01/11/2021","08/12/2021",
                "25/12/2021","26/12/2021"
        };
        for (String date : italiaDates) {
            dataSource.add("Italia", date.substring(3,5), 1);
        }

        String[] moldaviaDates = {
                "01/01/2021","07/01/2021","08/01/2021","08/03/2021","01/05/2021",
                "02/05/2021","03/05/2021","09/05/2021","10/05/2021","01/06/2021",
                "27/08/2021","31/08/2021","14/10/2021"
        };
        for (String date : moldaviaDates) {
            dataSource.add("Moldavia", date.substring(3,5), 1);
        }

        return dataSource;
    }

    public static void main(String[] args) {
        new CrosstabReport();
    }
}