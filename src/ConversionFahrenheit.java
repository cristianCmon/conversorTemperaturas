import java.util.concurrent.Callable;

public class ConversionFahrenheit implements Callable<Double> {

    private double temperaturaCelsius;


    public ConversionFahrenheit(double temperatura) {
        this.temperaturaCelsius = temperatura;
    }


    @Override
    public Double call() throws Exception {
        return (temperaturaCelsius * 9/5) + 32;
    }
}
