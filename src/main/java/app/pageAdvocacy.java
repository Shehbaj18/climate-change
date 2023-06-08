package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class pageAdvocacy implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/advocacy.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" +
                "<title> Advocate for change</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='advocacy.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        html = html + """
            <div class='topnav'>
                <a href='/'>Homepage</a>
                <a href='mission.html'>Climate action hub</a>
                <a href='Learning.html'>LearningandAwareness</a>
                <a href='advice.html'>Advice for individual</a>
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Advocate for change</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Content for climate change advocacy
        html = html + """
            <h2>Climate Change Advocacy</h2>
            <p>People are urged to take up climate change advocacy through our website. Climate change is a global challenge that requires collective action. Here are some ways you can get involved and make a difference:</p>
            
            <h3>1. Contact Legislators</h3>
            <p>Reach out to your local, regional, and national legislators to express your concerns about climate change. Share your thoughts on the importance of implementing sustainable policies and supporting environmental initiatives.</p>
            
            <h3>2. Support Environmental Causes</h3>
            <p>Back organizations and initiatives that are actively working towards mitigating climate change and protecting the environment. Contribute your time, resources, or financial support to projects that align with your values and promote sustainable practices.</p>
            
            <h3>3. Participate in Community Projects</h3>
            <p>Engage in neighborhood projects and community initiatives focused on climate action. Join local environmental groups, participate in tree planting events, clean-up drives, and awareness campaigns to foster a sense of collective responsibility and inspire others to take action.</p>
            
            <h3>4. Spread Awareness</h3>
            <p>Use your voice and platforms to raise awareness about climate change. Share informative content, articles, and videos on social media, organize educational events, and engage in conversations with friends, family, and colleagues to increase understanding and promote sustainable behaviors.</p>
            
            <h3>5. Advocate for Sustainable Policies</h3>
            <p>Stay informed about climate policies and advocate for sustainable practices at local, regional, and national levels. Write letters, sign petitions, and join advocacy campaigns to influence policy decisions and promote the adoption of environmentally friendly practices.</p>
        """;

        // Close Content div
        html = html + "</div>";

        // Footer
        html = html + """
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (Apr23)</p>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";

        // Makes Javalin render the webpage
        context.html(html);
    }
}
