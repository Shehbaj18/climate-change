package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class PageST2A implements Handler {

    public static final String URL = "/page2A.html";
    private static final String DATABASE = "jdbc:sqlite:Database/climate.db";

    private JDBCConnection jdbcConnection;

    public PageST2A() {
        this.jdbcConnection = new JDBCConnection();
    }

    @Override
    public void handle(Context context) throws Exception {
        String html = "<html>";

        html += "<head>" +
                "<title>Global Data Explorer</title>" +
                "<link rel='stylesheet' type='text/css' href='st2a.css' />" +
                "</head>";

        html += "<body>";

        html += """
            <div class='topnav'>
            <a href='/'>Homepage</a>
            <a href='mission.html'>Climate Action Hub</a>
            <a href='page2A.html'>Global Data Explorer</a>
            <a href='page2B.html'>Temperature Variations Explorer</a>
            <a href='page3A.html'>Sub Task 3.A</a>
            <a href='page3B.html'>Sub Task 3.B</a>
            </div>
        """;

        html += """
            <div class='header'>
                <h1>Global Data Explorer</h1>
            </div>
        """;

        html += "<div class='content'>";
        html += "<h2>Data Selection</h2>";

        html += """
            <div id='temperature-data'>
                <h3>Temperature Data</h3>
                <form action='/temperature-data' method='post'>
                    <label for='temperature-year'>Select Year:</label>
                    <input type='text' id='temperature-year' name='temperature-year' placeholder='YYYY'>
                    <br><br>
                    <label for='temperature-view'>Select View:</label>
                    <select id='temperature-view' name='temperature-view'>
                        <option value='country'>Country</option>
                        <option value='world'>World</option>
                    </select>
                    <br><br>
                    <button type='submit'>Get Data</button>
                </form>
                <br><br>
                <div id='temperature-data-container'>
                    <!-- Display the retrieved temperature data here -->
                    {TEMPERATURE_DATA}
                </div>
            </div>
            <br><br>
        """;

        html += """
            <div id='population-data'>
                <h3>Population Data</h3>
                <form action='/population-data' method='post'>
                    <label for='population-year'>Select Year:</label>
                    <input type='text' id='population-year' name='population-year' placeholder='YYYY'>
                    <br><br>
                    <label for='population-country-select'>Select Country:</label>
                    <select id='population-country-select' name='population-country'>
                        <!-- Generate country options dynamically -->
                        {COUNTRY_OPTIONS}
                    </select>
                    <br><br>
                    <button type='submit'>Get Data</button>
                </form>
                <br><br>
                <div id='population-data-container'></div>
            </div>
            <br><br>
        """;

        html += "</div>"; // Close content div
        html += "</body>";
        html += "</html>";

        String countryOptions = generateCountryOptions();
        html = html.replace("{COUNTRY_OPTIONS}", countryOptions);

        // Handle form submission to retrieve temperature data
        if (context.formParamMap().containsKey("temperature-year")) {
            String selectedYearStr = context.formParam("temperature-year");
            int selectedYear = Integer.parseInt(selectedYearStr);
            String selectedView = context.formParam("temperature-view");

            List<TemperatureData> temperatureDataList;
            if (selectedView.equals("country")) {
                temperatureDataList = getTemperatureData(selectedYear, true);
            } else {
                temperatureDataList = getTemperatureData(selectedYear, false);
            }

            StringBuilder temperatureDataHTML = new StringBuilder();
            if (!temperatureDataList.isEmpty()) {
                temperatureDataHTML.append("<table>");
                temperatureDataHTML.append("<tr><th>Year</th><th>Average Temperature</th><th>Minimum Temperature</th><th>Maximum Temperature</th></tr>");
                for (TemperatureData temperatureData : temperatureDataList) {
                    temperatureDataHTML.append("<tr>");
                    temperatureDataHTML.append("<td>").append(temperatureData.getYear()).append("</td>");
                    temperatureDataHTML.append("<td>").append(temperatureData.getAverageTemperature()).append("</td>");
                    temperatureDataHTML.append("<td>").append(temperatureData.getMinimumTemperature()).append("</td>");
                    temperatureDataHTML.append("<td>").append(temperatureData.getMaximumTemperature()).append("</td>");
                    temperatureDataHTML.append("</tr>");
                }
                temperatureDataHTML.append("</table>");
            } else {
                temperatureDataHTML.append("<p>No temperature data available for the selected year and view.</p>");
            }

            html = html.replace("{TEMPERATURE_DATA}", temperatureDataHTML.toString());
        } else {
            html = html.replace("{TEMPERATURE_DATA}", ""); // Empty placeholder if no temperature data is retrieved
        }

        context.html(html);
    }

    private String generateCountryOptions() {
        // Retrieve the country data from the database or any other source
        List<String> countries = jdbcConnection.getCountries();

        StringBuilder options = new StringBuilder();
        options.append("<option value=''>Choose Country</option>"); // Add a "Choose Country" option
        for (String country : countries) {
            options.append("<option value='").append(country).append("'>").append(country).append("</option>");
        }

        return options.toString();
    }

    public List<TemperatureData> getTemperatureData(int year, boolean byCountry) {
        List<TemperatureData> temperatureDataList = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(DATABASE)) {
            String query;
            if (byCountry) {
                query = "SELECT * FROM Country WHERE Year = ?";
            } else {
                query = "SELECT * FROM World WHERE Year = ?";
            }
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setInt(1, year);

            ResultSet results = preparedStatement.executeQuery();

            while (results.next()) {
                int fetchedYear = results.getInt("Year");
                double averageTemperature = results.getDouble("Average_Temperature");
                double minimumTemperature = results.getDouble("Minimum_Temperature");
                double maximumTemperature = results.getDouble("Maximum_Temperature");
                double landOceanAvgTemperature = results.getDouble("Landoceanavgtemp");
                double landOceanMinTemperature = results.getDouble("Landoceanmintemp");
                double landOceanMaxTemperature = results.getDouble("Landoceanmaxtemp");

                // Create TemperatureData object and add it to the list
                TemperatureData temperatureData = new TemperatureData(fetchedYear, averageTemperature, minimumTemperature,
                        maximumTemperature, landOceanAvgTemperature, landOceanMinTemperature, landOceanMaxTemperature);

                temperatureDataList.add(temperatureData);
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

        return temperatureDataList;
    }
}
