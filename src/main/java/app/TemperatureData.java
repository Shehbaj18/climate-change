package app;
public class TemperatureData {
    private int year;
    private double averageTemperature;
    private double minimumTemperature;
    private double maximumTemperature;
    private double landOceanAvgTemperature;
    private double landOceanMinTemperature;
    private double landOceanMaxTemperature;

    public TemperatureData() {
    }

    public TemperatureData(int year, double averageTemperature, double minimumTemperature, double maximumTemperature,
                           double landOceanAvgTemperature, double landOceanMinTemperature, double landOceanMaxTemperature) {
        this.year = year;
        this.averageTemperature = averageTemperature;
        this.minimumTemperature = minimumTemperature;
        this.maximumTemperature = maximumTemperature;
        this.landOceanAvgTemperature = landOceanAvgTemperature;
        this.landOceanMinTemperature = landOceanMinTemperature;
        this.landOceanMaxTemperature = landOceanMaxTemperature;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getAverageTemperature() {
        return averageTemperature;
    }

    public void setAverageTemperature(double averageTemperature) {
        this.averageTemperature = averageTemperature;
    }

    public double getMinimumTemperature() {
        return minimumTemperature;
    }

    public void setMinimumTemperature(double minimumTemperature) {
        this.minimumTemperature = minimumTemperature;
    }

    public double getMaximumTemperature() {
        return maximumTemperature;
    }

    public void setMaximumTemperature(double maximumTemperature) {
        this.maximumTemperature = maximumTemperature;
    }

    public double getLandOceanAvgTemperature() {
        return landOceanAvgTemperature;
    }

    public void setLandOceanAvgTemperature(double landOceanAvgTemperature) {
        this.landOceanAvgTemperature = landOceanAvgTemperature;
    }

    public double getLandOceanMinTemperature() {
        return landOceanMinTemperature;
    }

    public void setLandOceanMinTemperature(double landOceanMinTemperature) {
        this.landOceanMinTemperature = landOceanMinTemperature;
    }

    public double getLandOceanMaxTemperature() {
        return landOceanMaxTemperature;
    }

    public void setLandOceanMaxTemperature(double landOceanMaxTemperature) {
        this.landOceanMaxTemperature = landOceanMaxTemperature;
    }

    @Override
    public String toString() {
        return "TemperatureData{" +
                "year=" + year +
                ", averageTemperature=" + averageTemperature +
                ", minimumTemperature=" + minimumTemperature +
                ", maximumTemperature=" + maximumTemperature +
                ", landOceanAvgTemperature=" + landOceanAvgTemperature +
                ", landOceanMinTemperature=" + landOceanMinTemperature +
                ", landOceanMaxTemperature=" + landOceanMaxTemperature +
                '}';
    }

    public void setValue(double averageTemperature2) {
    }

    public String getValue() {
        return null;
    }

    public void setState(String state) {
    }
}
