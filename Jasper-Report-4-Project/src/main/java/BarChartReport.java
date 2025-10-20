import static net.sf.dynamicreports.report.builder.DynamicReports.*;

import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.style.FontBuilder;
import net.sf.dynamicreports.report.datasource.DRDataSource;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRDataSource;

public class BarChartReport {

    public BarChartReport() {
        build();
    }

    private void build() {
        FontBuilder boldFont = stl.fontArialBold().setFontSize(12);

        TextColumnBuilder<String> countryColumn = col.column("Country", "country", type.stringType());
        TextColumnBuilder<String> monthColumn = col.column("Month", "month", type.stringType());
        TextColumnBuilder<Integer> countColumn = col.column("Holidays", "count", type.integerType());

        try {
            report()
                    .summary(
                            cht.barChart()
                                    .setTitle("Holidays")
                                    .setTitleFont(boldFont)
                                    .setCategory(monthColumn)
                                    .series(
                                            cht.serie(countColumn).setSeries(countryColumn))
                                            .setShowValues(true)
                                    .setCategoryAxisFormat(
                                            cht.axisFormat().setLabel("Country"))
                    )
                    .setDataSource(createDataSource())
                    .show();
        } catch (DRException e) {
            e.printStackTrace();
        }
    }

    private JRDataSource createDataSource() {
        DRDataSource dataSource = new DRDataSource("country", "month", "count");

        String[] monthNames = {"", "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};

        String[] italiaDates = {
                "01/01/2021","06/01/2021","04/04/2021","05/04/2021","25/04/2021",
                "01/05/2021","02/06/2021","15/08/2021","01/11/2021","08/12/2021",
                "25/12/2021","26/12/2021"
        };
        for (String date : italiaDates) {
            int monthNum = Integer.parseInt(date.substring(3,5));
            dataSource.add("Italia", monthNames[monthNum], 1);
        }

        String[] moldaviaDates = {
                "01/01/2021","07/01/2021","08/01/2021","08/03/2021","01/05/2021",
                "02/05/2021","03/05/2021","09/05/2021","10/05/2021","01/06/2021",
                "27/08/2021","31/08/2021","14/10/2021","25/12/2021"
        };
        for (String date : moldaviaDates) {
            int monthNum = Integer.parseInt(date.substring(3,5));
            dataSource.add("Moldavia", monthNames[monthNum], 1);
        }

        return dataSource;
    }

    public static void main(String[] args) {
        new BarChartReport();
    }
}