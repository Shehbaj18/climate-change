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

    public List<TemperatureData> getTemperatureData(int year) {
        List<TemperatureData> temperatureDataList = new ArrayList<>();
    
        try (Connection connection = DriverManager.getConnection(DATABASE)) {
            String query = "SELECT * FROM World WHERE Year = ?";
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
                double landOceanMaxTemperature = results.getDouble("LandoceanmaxTemp");
    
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
    
    public List<CountryData> getCountryData(int year, String temperatureType) {
        List<CountryData> countryDataList = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(DATABASE)) {
            String query = "SELECT Year, Average_Temperature, Minimum_Temperature, Maximum_Temperature, Country FROM country_temp WHERE Year = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setInt(1, year);

            ResultSet results = preparedStatement.executeQuery();

            while (results.next()) {
                int fetchedYear = results.getInt("Year");
                double averageTemperature = results.getDouble("Average_Temperature");
                double minimumTemperature = results.getDouble("Minimum_Temperature");
                double maximumTemperature = results.getDouble("Maximum_Temperature");
                String country = results.getString("Country");

                // Create CountryData object and add it to the list
                CountryData countryData = new CountryData();
                countryData.setYear(fetchedYear);
                countryData.setCountry(country);

                // Set the temperature value based on the selected temperature type
                if (temperatureType.equalsIgnoreCase("average")) {
                    countryData.setValue(averageTemperature);
                } else if (temperatureType.equalsIgnoreCase("minimum")) {
                    countryData.setValue(minimumTemperature);
                } else if (temperatureType.equalsIgnoreCase("maximum")) {
                    countryData.setValue(maximumTemperature);
                }

                countryDataList.add(countryData);
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

        return countryDataList;
    }

    public static void main(String[] args) {
        JDBCConnection jdbcConnection = new JDBCConnection();

        // Example usage of getStudents method
        List<Student> students = jdbcConnection.getStudents();
        for (Student student : students) {
            System.out.println("Student: id=" + student.getId() + ", name=" + student.getName() + ", email=" + student.getEmail());
        }

        // Example usage of getTemperatureData method
        List<TemperatureData> temperatureData = jdbcConnection.getTemperatureData(2022);
        for (TemperatureData data : temperatureData) {
            System.out.println("Temperature Data: year=" + data.getYear() + ", value=" + data.getValue());
        }

        // Example usage of getCountryData method
        List<CountryData> countryData = jdbcConnection.getCountryData(2022, "average");
        for (CountryData data : countryData) {
            System.out.println("Country Data: year=" + data.getYear() + ", country=" + data.getCountry() + ", value=" + data.getValue());
        }
    }
    
    
        
      
        
   
    
        public List<TemperatureData> getStateTemperatureData(int year, String temperatureType) {
            List<TemperatureData> temperatureDataList = new ArrayList<>();
    
            try (Connection connection = DriverManager.getConnection(DATABASE)) {
                String query = "SELECT Year, Average_Temperature, Minimum_Temperature, Maximum_Temperature, State FROM state_temp WHERE Year = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
    
                preparedStatement.setInt(1, year);
    
                ResultSet results = preparedStatement.executeQuery();
    
                while (results.next()) {
                    int fetchedYear = results.getInt("Year");
                    double averageTemperature = results.getDouble("Average_Temperature");
                    double minimumTemperature = results.getDouble("Minimum_Temperature");
                    double maximumTemperature = results.getDouble("Maximum_Temperature");
                    String state = results.getString("State");
    
                    // Create TemperatureData object and add it to the list
                    TemperatureData temperatureData = new TemperatureData();
                    temperatureData.setYear(fetchedYear);
                    temperatureData.setState(state);
    
                    // Set the temperature value based on the selected temperature type
                    if (temperatureType.equalsIgnoreCase("average")) {
                        temperatureData.setValue(averageTemperature);
                    } else if (temperatureType.equalsIgnoreCase("minimum")) {
                        temperatureData.setValue(minimumTemperature);
                    } else if (temperatureType.equalsIgnoreCase("maximum")) {
                        temperatureData.setValue(maximumTemperature);
                    }
    
                    temperatureDataList.add(temperatureData);
                }
    
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
    
            return temperatureDataList;
        }
    
        public List<String> getCountries() {
            List<String> countries = new ArrayList<>();
    
            try (Connection connection = DriverManager.getConnection(DATABASE)) {
                Statement statement = connection.createStatement();
                statement.setQueryTimeout(30);
    
                String query = "SELECT DISTINCT Country FROM city_temp";
                ResultSet results = statement.executeQuery(query);
    
                while (results.next()) {
                    String country = results.getString("Country");
                    countries.add(country);
                }
    
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
    
            return countries;
    
        }
        public List<TemperatureData> getStateTemperatureData(int year, String temperatureType, String state) {
            List<TemperatureData> temperatureDataList = new ArrayList<>();
        
            try (Connection connection = DriverManager.getConnection(DATABASE)) {
                String query = "SELECT Year, Average_Temperature, Minimum_Temperature, Maximum_Temperature, State FROM city_temp WHERE Year = ? AND State = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        
                preparedStatement.setInt(1, year);
                preparedStatement.setString(2, state);
        
                ResultSet results = preparedStatement.executeQuery();
        
                while (results.next()) {
                    int fetchedYear = results.getInt("Year");
                    double averageTemperature = results.getDouble("Average_Temperature");
                    double minimumTemperature = results.getDouble("Minimum_Temperature");
                    double maximumTemperature = results.getDouble("Maximum_Temperature");
        
                    // Create TemperatureData object and add it to the list
                    TemperatureData temperatureData = new TemperatureData();
                    temperatureData.setYear(fetchedYear);
                    temperatureData.setState(state);
        
                    // Set the temperature value based on the selected temperature type
                    if (temperatureType.equalsIgnoreCase("average")) {
                        temperatureData.setValue(averageTemperature);
                    } else if (temperatureType.equalsIgnoreCase("minimum")) {
                        temperatureData.setValue(minimumTemperature);
                    } else if (temperatureType.equalsIgnoreCase("maximum")) {
                        temperatureData.setValue(maximumTemperature);
                    }
        
                    temperatureDataList.add(temperatureData);
                }
        
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        
            return temperatureDataList;
        }
        public List<PopulationData> getPopulationData(int year, String country) {
            List<PopulationData> populationDataList = new ArrayList<>();
        
            try (Connection connection = DriverManager.getConnection(DATABASE)) {
                String query = "SELECT Name, CountryCode, Year, Population FROM population_table WHERE Year = ? AND Name = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        
                preparedStatement.setInt(1, year);
                preparedStatement.setString(2, country);
        
                ResultSet results = preparedStatement.executeQuery();
        
                while (results.next()) {
                    String name = results.getString("Name");
                    String countryCode = results.getString("CountryCode");
                    int fetchedYear = results.getInt("Year");
                    int population = results.getInt("Population");
        
                    // Create PopulationData object and add it to the list
                    PopulationData populationData = new PopulationData(name, countryCode, fetchedYear, population);
                    populationDataList.add(populationData);
                }
        
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        
            return populationDataList;
        }
        
    }



    