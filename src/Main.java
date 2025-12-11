
/*
Conversor de temperaturas paralelo

 OBJETIVO:
 Convertir una lista de temperaturas de Celsius a Fahrenheit usando
 un FixedThreadPool de 2 hilos. Cada conversión debe ser un Callable<Double>.

 FÓRMULA: F = C * 9/5 + 32

 LISTA DE ENTRADA: [0, 10, 20, 30, 40, 50, 100]

 REQUISITOS:
 1. Crear un Callable<Double> que convierta una temperatura
 2. Usar ExecutorService con FixedThreadPool de 2 hilos
 3. Usar Future para recoger los resultados
 4. Mostrar tabla con Celsius -> Fahrenheit
 5. Cerrar correctamente el executor
*/


import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {

        double[] temperaturasCelsius = {0, 10, 20, 30, 40, 50, 100};
        ExecutorService executor = Executors.newFixedThreadPool(2);

        System.out.println("\nConversor Celsius - Farenheit\n");

        for (int i = 0; i < temperaturasCelsius.length; i++) {
            Future<Double> future = executor.submit(new ConversionFahrenheit(temperaturasCelsius[i]));

            try {
                Double temperaturaFarenheit = future.get();
                System.out.println("🌡️ " + temperaturasCelsius[i] + "ºC - " + temperaturaFarenheit + "ºF");

            } catch (InterruptedException | ExecutionException e) {
                System.err.println("❌ Error: " + e.getMessage());
            }
        }

        executor.shutdown();
    }

}
