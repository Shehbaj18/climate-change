package app;
public class PopulationData {
    private String countryName;
    private String countryCode;
    private int year;
    private int population;

    public PopulationData(String countryName, String countryCode, int year, int population) {
        this.countryName = countryName;
        this.countryCode = countryCode;
        this.year = year;
        this.population = population;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    @Override
    public String toString() {
        return "PopulationData{" +
                "countryName='" + countryName + '\'' +
                ", countryCode='" + countryCode + '\'' +
                ", year=" + year +
                ", population=" + population +
                '}';
    }
}
