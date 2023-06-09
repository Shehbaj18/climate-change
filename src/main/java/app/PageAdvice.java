package app;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class PageAdvice implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/advice.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" +
                "<title>Advice for Individuals</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='advice.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        html = html + """
            <div class='topnav'>
            <a href='/'>Homepage</a>
            <a href='mission.html'>Climate action hub</a>
            <a href='Learning.html'>LearningandAwareness</a>
            <a href='advocacy.html'>Climate Change Advocacy</a>
               
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Advice for individual</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Content for advice for individuals
        html = html + """
            <h2>Advice for Individuals</h2>
            <p>Individuals play a crucial role in addressing climate change. Here are some actionable advice for individuals to make a positive impact:</p>
            <ul>
                <li>Reduce your carbon footprint: Limit greenhouse gas emissions by conserving energy. Opt for energy-efficient appliances, turn off lights when not in use, use public transportation or carpool, and consider cycling or walking for shorter distances.</li>
                <li>Choose renewable energy: Transition to renewable energy sources such as solar or wind power for your home electricity needs. If available, consider switching to a green energy provider.</li>
                <li>Minimize waste: Practice the 3 R's - Reduce, Reuse, and Recycle. Reduce waste by opting for reusable products, avoid single-use plastics, and buy products with minimal packaging. Reuse items when possible, and recycle materials properly.</li>
                <li>Conserve water: Be mindful of water usage by fixing leaks, taking shorter showers, and using water-efficient appliances. Additionally, consider collecting rainwater for outdoor use.</li>
                <li>Support sustainable transportation: Choose eco-friendly transportation options like biking, walking, or using public transit whenever feasible. If you need a car, consider electric or hybrid vehicles.</li>
                <li>Advocate for change: Engage in conversations about climate change, educate others, and support policies and initiatives that promote sustainability and address climate issues. Use your voice to encourage businesses, communities, and governments to prioritize climate action</li>
                <li>Plant trees and support reforestation efforts: Trees absorb carbon dioxide and help combat climate change. Participate in tree-planting initiatives or support organizations working towards reforestation and forest conservation.<li/>
                <li>Stay informed and engage: Continuously educate yourself about climate change and its impacts. Stay updated on scientific research and policy developments. Engage with organizations, community groups, and online platforms to learn, collaborate, and contribute to climate action.</li>
                </ul>
                <p1>Remember, individual actions, when multiplied, can make a significant difference in addressing climate change. By adopting sustainable practices and inspiring others to do the same, individuals can collectively contribute to a more sustainable and resilient future.</p2>





            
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
