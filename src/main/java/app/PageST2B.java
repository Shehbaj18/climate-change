package app;
import java.util.List;
import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class PageST2B implements Handler {

    public static final String URL = "/page2B.html";
    private JDBCConnection jdbcConnection;
    private static final String DATABASE = "jdbc:sqlite:Database/climate.db";

    public PageST2B() {
        this.jdbcConnection = new JDBCConnection();
    }

    @Override
    public void handle(Context context) throws Exception {
        String html = "<html>";

        html += "<head>" +
                "<title>Global Data Explorer</title>" +
                "<link rel='stylesheet' type='text/css' href='ST2B.css' />" +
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

        html += """
            <div id='State-data'>
                <h3>State Data</h3>
                <form action='/page2B.html' method='post'>
                    <label for='start-year'>Select Start Year:</label>
                    <input type='text' id='start-year' name='start-year' placeholder='YYYY'>
                    <br><br>
                    <label for='end-year'>Select End Year:</label>
                    <input type='text' id='end-year' name='end-year' placeholder='YYYY'>
                    <br><br>
                    <label for='selected-state'>Select State:</label>
                    <select id='selected-state' name='selected-state'>
                        <!-- Populate dropdown options with states from the database -->
                        {STATE_OPTIONS}
                    </select>
                    <br><br>
                    <button type='submit'>Get Data</button>
                </form>
                <br><br>
                <div id='State-data-container'>
                    <!-- Display the retrieved temperature data here -->
                    {STATE_DATA}
                </div>
            </div>
            <br><br>
        """;

        // Retrieve the list of states from the database
        List<String> stateOptions = jdbcConnection.getStates();

        // Generate the HTML options for the state dropdown menu
        StringBuilder stateOptionsHtml = new StringBuilder();
        for (String stateOption : stateOptions) {
            stateOptionsHtml.append("<option value='").append(stateOption).append("'>").append(stateOption).append("</option>");
        }

        // Update the HTML code with the state options
        html = html.replace("{STATE_OPTIONS}", stateOptionsHtml.toString());

        html += "</div>"; // Close content div

        // Handle state form submission
        if (context.method().equals("POST")) {
            int startYear = Integer.parseInt(context.formParam("start-year"));
            int endYear = Integer.parseInt(context.formParam("end-year"));
            String selectedState = context.formParam("selected-state");

            // Retrieve the temperature data based on the selected parameters
            List<StateCountry> stateCountryDataList = jdbcConnection.getStateCountryDataByCountryAndState(startYear, endYear, selectedState);

            html += "<h3>Temperature Data - State</h3>";
            html += "<table>";
            html += "<tr><th>Start Year</th><th>Average Temperature</th><th>Minimum Temperature</th><th>Maximum Temperature</th><th>State</th><th>Country</th></tr>";
            for (StateCountry stateCountry : stateCountryDataList) {
                html += "<tr>";
                html += "<td>" + stateCountry.getStartYear() + "</td>";
                html += "<td>" + stateCountry.getAverageTemperature() + "</td>";
                html += "<td>" + stateCountry.getMinimumTemperature() + "</td>";
                html += "<td>" + stateCountry.getMaximumTemperature() + "</td>";
                html += "<td>" + stateCountry.getState() + "</td>";
                html += "<td>" + stateCountry.getCountry() + "</td>";
                html += "</tr>";
            }
            html += "</table>";
        }
html += """
    <div id='City-data'>
        <h3>City Data</h3>
        <form action='/page2B.html' method='post'>
            <label for='startYearCity'>Select start year:</label>
            <input type='text' id='startYearCity' name='startYearCity' placeholder='YYYY'>
            <br><br>
            <label for='endYearCity'>Select end year:</label>
            <input type='text' id='endYearCity' name='endYearCity' placeholder='YYYY'>
            <br><br>
            <label for='selected-city'>Select a city:</label>
            <select id='selected-city' name='selected-city'>
                <!-- Populate dropdown options with cities from the database -->
                {CITY_OPTIONS}
            </select>
            <br><br>
            <button type='submit'>Get Data</button>
        </form>
        <br><br>
        <div id='City-data-container'>
            <!-- Display the retrieved temperature data here -->
            {CITY_DATA}
        </div>
    </div>
    <br><br>
""";

// Retrieve the list of cities from the database
List<String> cities = jdbcConnection.getCities();

// Generate the HTML options for the city dropdown menu
StringBuilder cityOptionsHtml = new StringBuilder();
for (String city : cities) {
    cityOptionsHtml.append("<option value='").append(city).append("'>").append(city).append("</option>");
}

// Update the HTML code with the city options
html = html.replace("{CITY_OPTIONS}", cityOptionsHtml.toString());

// Handle city form submission
// ...
String startYearCityStr = context.formParam("startYearCity");
String endYearCityStr = context.formParam("endYearCity");
String selectedCity = context.formParam("selected-city");

int startYearCity = 0;
int endYearCity = 0;

if (startYearCityStr != null && !startYearCityStr.isEmpty()) {
    try {
        startYearCity = Integer.parseInt(startYearCityStr);
    } catch (NumberFormatException e) {
        // Handle invalid input or display an error message
        // You can add appropriate error handling logic here
    }
}

if (endYearCityStr != null && !endYearCityStr.isEmpty()) {
    try {
        endYearCity = Integer.parseInt(endYearCityStr);
    } catch (NumberFormatException e) {
        // Handle invalid input or display an error message
        // You can add appropriate error handling logic here
    }
}




    // Retrieve the temperature data based on the selected parameters
    List<CityData> cityDataList = jdbcConnection.getCityDataByCity(selectedCity, startYearCity, endYearCity);

    html += "<h3>Temperature Data - City</h3>";
    html += "<table>";
    html += "<tr><th>Start Year</th><th>Average Temperature</th><th>Minimum Temperature</th><th>Maximum Temperature</th><th>City</th><th>Country</th></tr>";
    for (CityData cityData : cityDataList) {
        html += "<tr>";
        html += "<td>" + cityData.getStartYear() + "</td>";
        html += "<td>" + cityData.getAverageTemperature() + "</td>";
        html += "<td>" + cityData.getMinimumTemperature() + "</td>";
        html += "<td>" + cityData.getMaximumTemperature() + "</td>";
        html += "<td>" + cityData.getCity() + "</td>";
        html += "<td>" + cityData.getCountry() + "</td>";
        html += "</tr>";
    }
    html += "</table>";



html += "</form>";



        
        html += "</div>"; // Close content div

        html += "<div class='footer'>";
        html += "<p>Global Data Explorer - Climate Action Hub</p>";
        html += "</div>";

        html += "</body>";
        html += "</html>";

        context.html(html);
    }
}
