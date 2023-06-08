package app;

import java.util.List;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class PageIndex implements Handler {

    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {
        String html = "<html>";

        html = html + "<head>" +
                "<title>Climate Change awareness</title>";

        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        html = html + "<body>";

        html = html + """
            <div class='topnav'>
                <a href='/'>Homepage</a>
                <a href='mission.html'>Climate Action hub</a>
                <a href='page2A.html'>Global Data Explorer</a>
                <a href='page2B.html'>Temperature Variations Explorer</a>
                <a href='page3A.html'>Sub Task 3.A</a>
                <a href='page3B.html'>Sub Task 3.B</a>
            </div>
        """;

        html += "<div class='header'>";
        html += "<h1>Climate Change Awareness</h1>";
        html += "</div>";

        html = html + "<div class='content'>";

        html = html + """
            <p>We are the first generation to feel the impact of climate change and the last generation that can do something about it. Climate change poses a 
            significant threat to our planet's ecosystems, biodiversity, and human well-being. It is crucial that we take immediate action to address this global issue.</p>
            <img src='/bbb.png' alt='index Image' class='centered-image' width='70%'>
          
            <h2>Mission Statement</h2>
            <p>Our mission is to raise awareness about climate change and its impact on the planet. We strive to empower individuals, communities, and organizations to take action towards mitigating climate change and creating a sustainable future for all.</p>
            <h2>Who We Are</h2>
            <p>We are a passionate team dedicated to promoting climate change awareness and advocating for sustainable solutions. Together, we believe that by working collectively, we can make a positive impact on the environment and secure a better future for generations to come.</p>
            <p>Meet our team:</p>
            <ul>
        """;

        // Retrieve team member names from the student database
        JDBCConnection jdbcConnection = new JDBCConnection();
        List<Student> students = jdbcConnection.getStudents();
        System.out.println("Retrieved " + students.size() + " students from the database.");

        for (Student student : students) {
            html += "<li>" + student.getName() + "</li>";
        }

        html += "</ul>";

        html = html + """
            </div>
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (Apr23)</p>
            </div>
        """;

        html = html + "</body>" + "</html>";

        context.html(html);
    }
}
