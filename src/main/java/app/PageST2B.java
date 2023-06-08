package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PageST2B implements Handler {

    public static final String URL = "/page2b.html";
    private JDBCConnection jdbcConnection;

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
        html += "<h2>Data Selection</h2>";

        html += """
            <div id='temperature-data'>
                <h3>Temperature Data</h3>
                <form action='/temperature-data' method='GET'>
                    <label for='temperature-year'>Select Year:</label>
                    <input type='text' id='temperature-year' name='temperature-year' placeholder='YYYY'>
                    <br><br>
                    <label for='temperature-view'>View:</label>
                    <select id='temperature-view' name='temperature-view' onchange='toggleView()'>
                        <option value='city'>City</option>
                        <option value='state'>State</option>
                    </select>
                    <br><br>
                    <div id='state-view' style='display: none;'>
                        <label for='temperature-state'>Select State:</label>
                        <select id='temperature-state' name='temperature-state'>
                            <!-- Add your state options here -->
                            <option value='state1'>State 1</option>
                            <option value='state2'>State 2</option>
                            <option value='state3'>State 3</option>
                        </select>
                    </div>
                    <div id='city-view' style='display: none;'>
                        <label for='temperature-city'>Select City:</label>
                        <select id='temperature-city' name='temperature-city'>
                            <!-- Fetch cities from database and populate options -->
                            <!-- Example code for populating options -->
                            <!-- <% List<String> cities = jdbcConnection.getCities(); %>
                            <% for (String city : cities) { %>
                                <option value='<%= city %>'><%= city %></option>
                            <% } %> -->
                        </select>
                    </div>
                    <br>
                    <button type='submit'>Get Temperature Data</button>
                </form>
                <br><br>
                <div id='temperature-data-container'></div>
            </div>
            <br><br>
        """;

        html += """
            <script>
                function toggleView() {
                    var viewSelect = document.getElementById('temperature-view');
                    var stateView = document.getElementById('state-view');
                    var cityView = document.getElementById('city-view');
                    
                    if (viewSelect.value === 'state') {
                        stateView.style.display = 'block';
                        cityView.style.display = 'none';
                    } else {
                        stateView.style.display = 'none';
                        cityView.style.display = 'block';
                    }
                }
            </script>
        """;

        html += "</div>"; // Close content div

        html += "<div class='footer'>";
        html += "<p>Global Data Explorer - Climate Action Hub</p>";
        html += "</div>";

        html += "</body>";
        html += "</html>";

        context.html(html);
    }
}
