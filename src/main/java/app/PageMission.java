package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class PageMission implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html += "<head><title>Climate action hub</title>";
        html += "<link rel='stylesheet' type='text/css' href='mission.css' /></head>";

        // Add the body
        html += "<body>";

        // Add the topnav
        html += "<div class='topnav'>";
        html += "<a href='/'>Homepage</a>";
        html += "<a href='mission.html'>Climate action hub</a>";
        html += "<a href='Learning.html'>LearningandAwareness</a>";
        html += "<a href='advice.html'>Advice for individual</a>";
        html += "<a href='advocacy.html'>Climate Change Advocacy</a>";
        html += "</div>";

        // Add header content block
        html += "<div class='header'>";
        html += "<h1>Climate Action hub</h1>";
        html += "</div>";

        // Add the content
        html += "<div class='content'>";
        
        // Add the image container with overlay
        html += "<div class='container'>";
        html += "<img src='fekjbe.png' alt='Avatar' class='image'>";
        html += "<div class='overlay'>THE BEST PLACE TO LEARN CLIMATE CHANGE</div>";
        html += "</div>";

        html += "</div>";
        html = html + """
            </div>
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (Apr23)</p>
            </div>
        """;
        // Close the body and HTML tags
        html += "</body></html>";

        // Makes Javalin render the webpage
        context.html(html);
    }
}
