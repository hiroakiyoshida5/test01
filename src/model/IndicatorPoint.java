package model;

public class IndicatorPoint {
    private int year;
    private double value;

    public IndicatorPoint(int year, double value){
        this.year = year;
        this.value = value;
    }

    public int getYear(){
        return year;
    }

    public double getValue(){
        return value;
    }
}
