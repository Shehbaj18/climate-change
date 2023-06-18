package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JDBCConnection {
    public static final String DATABASE = "jdbc:sqlite:Database/climate.db";
    public List<String> getStatesByCountry;

    public JDBCConnection() {
        System.out.println("Created JDBC Connection Object");
    }

    public List<Student> getStudents() {
        List<Student> students = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(DATABASE)) {
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT StudentId, name, email FROM Student";
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                int id = results.getInt("StudentId");
                String name = results.getString("name");
                String email = results.getString("email");

                System.out.println("Retrieved Student: id=" + id + ", name=" + name + ", email=" + email);

                Student student = new Student();
                student.setId(id);
                student.setName(name);
                student.setEmail(email);
                students.add(student);
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

        return students;
    }

   public List<TemperatureData> getTemperatureData(int startYear, int endYear, String selectedView, String selectedCountry) {
    List<TemperatureData> temperatureDataList = new ArrayList<>();

    try (Connection connection = DriverManager.getConnection(DATABASE)) {
        PreparedStatement stmt;

        if (selectedView.equals("country")) {
            String countryQuery = "SELECT * FROM country_temp WHERE Year >= ? AND Year <= ? AND Country = ?";
            stmt = connection.prepareStatement(countryQuery);
            stmt.setInt(1, startYear);
            stmt.setInt(2, endYear);
            stmt.setString(3, selectedCountry);
        } else {
            String worldQuery = "SELECT * FROM world WHERE Year >= ? AND Year <= ?";
            stmt = connection.prepareStatement(worldQuery);
            stmt.setInt(1, startYear);
            stmt.setInt(2, endYear);
        }
        
        System.out.println(stmt);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            int year = rs.getInt("Year");
            double averageTemperature = rs.getDouble("Average_Temperature");
            double minimumTemperature = rs.getDouble("Minimum_Temperature");
            double maximumTemperature = rs.getDouble("Maximum_Temperature");

            TemperatureData temperatureData = new TemperatureData(year, year, averageTemperature, minimumTemperature, maximumTemperature);
            temperatureDataList.add(temperatureData);
        }
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    }

    return temperatureDataList;
}


    public List<PopulationData> getPopulationData(int startYear, int endYear, String selectedCountry) {
    List<PopulationData> populationDataList = new ArrayList<>();

    try (Connection connection = DriverManager.getConnection(DATABASE)) {
        String query = "SELECT * FROM population_global WHERE Country_Name = ? AND Year >= ? AND Year <= ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, selectedCountry);
        stmt.setInt(2, startYear);
        stmt.setInt(3, endYear);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            int year = rs.getInt("Year");
            int population = rs.getInt("Population");
            // Retrieve other columns as needed

            PopulationData populationData = new PopulationData(year, population, selectedCountry, population);
            populationDataList.add(populationData);
        }
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    }

    return populationDataList;
}

    

    
        public List<String> getCountries() {
            List<String> countries = new ArrayList<>();
    
            try (Connection conn = DriverManager.getConnection(DATABASE)) {
                String query = "SELECT DISTINCT Country FROM Country_temp";
                PreparedStatement statement = conn.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
    
                while (resultSet.next()) {
                    String country = resultSet.getString("Country");
                    countries.add(country);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
    
            return countries;
        }

        public List<TemperatureData> getTemperatureDataByCountry(int selectedYear, String selectedCountry) {
            return null;
        }
    


    public List<StateCountry> getStateCountryDataByCountryAndState(int startYear, int endYear, String selectedState) {
    List<StateCountry> stateCountryDataList = new ArrayList<>();

    try (Connection connection = DriverManager.getConnection(DATABASE)) {
        String query = "SELECT Year, AVG(Average_Temperature) AS Average_Temperature, MIN(Minimum_Temperature) AS Minimum_Temperature, MAX(Maximum_Temperature) AS Maximum_Temperature, Country FROM state_temp WHERE State = ? AND Year >= ? AND Year <= ? GROUP BY Year, Country";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, selectedState);
        stmt.setInt(2, startYear);
        stmt.setInt(3, endYear);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            int year = rs.getInt("Year");
            double averageTemperature = rs.getDouble("Average_Temperature");
            double minimumTemperature = rs.getDouble("Minimum_Temperature");
            double maximumTemperature = rs.getDouble("Maximum_Temperature");
            String country = rs.getString("Country");

            StateCountry stateCountry = new StateCountry(year, averageTemperature, minimumTemperature, maximumTemperature, selectedState, country);
            stateCountryDataList.add(stateCountry);
        }
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    }

    return stateCountryDataList;
}


    public List<String> getStates() {
    List<String> states = new ArrayList<>();

    try (Connection connection = DriverManager.getConnection(DATABASE)) {
        String query = "SELECT DISTINCT State FROM state_temp";
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            String state = resultSet.getString("State");
            states.add(state);
        }
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    }

    return states;
}

public List<CityData> getCityDataByCity(String selectedCity, int startYear, int endYear) {
    List<CityData> cityDataList = new ArrayList<>();

    try (Connection connection = DriverManager.getConnection(DATABASE)) {
        String query = "SELECT Average_Temperature, Minimum_Temperature, Maximum_Temperature, Country " +
                "FROM city_temp " +
                "WHERE City = ? AND Year >= ? AND Year <= ? ";
        PreparedStatement stmt = connection.prepareStatement(query);
        
        stmt.setString(1, selectedCity);
        stmt.setInt(2, startYear);
        stmt.setInt(3, endYear);
        System.out.println(stmt);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            double averageTemperature = rs.getDouble("Average_Temperature");
            double minimumTemperature = rs.getDouble("Minimum_Temperature");
            double maximumTemperature = rs.getDouble("Maximum_Temperature");
            String country = rs.getString("Country");

            CityData cityData = new CityData(selectedCity, averageTemperature, minimumTemperature, maximumTemperature, country);
            cityData.setStartYear(startYear);
            cityData.setEndYear(endYear);
            cityDataList.add(cityData);
        }
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    }

    return cityDataList;
}




  public List<String> getCities() {
    List<String> cities = new ArrayList<>();

    try (Connection connection = DriverManager.getConnection(DATABASE)) {
        String query = "SELECT DISTINCT City FROM city_temp";
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            String city = resultSet.getString("City");
            cities.add(city);
            //System.out.println("Retrieved city: " + city);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return cities;
}



}



