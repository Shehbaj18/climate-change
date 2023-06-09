package app;

public class PopulationData {
    private String Name;
    private int year;
    private int population;

    public PopulationData(int year, String countryName, int population) {
        this.Name = countryName;
        this.year = year;
        this.population = population;
    }

    public String getCountryName() {
        return Name;
    }

    public void setCountryName(String countryName) {
        this.Name = countryName;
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
                "countryName='" + Name + '\'' +
                ", year=" + year +
                ", population=" + population +
                '}';
    }
}
