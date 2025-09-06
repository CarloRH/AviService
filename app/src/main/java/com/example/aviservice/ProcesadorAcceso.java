package com.example.aviservice;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class ProcesadorAcceso {
    private static final Map<String, Double> nacionalidadPonderacion = new HashMap<>();
    private static final Random random = new Random();

    static {
        // Ejemplo de ponderaciones por nacionalidad (puedes ajustar según necesidades)
        nacionalidadPonderacion.put("USA", 0.8);
        nacionalidadPonderacion.put("Canada", 0.7);
        nacionalidadPonderacion.put("Mexico", 0.6);
        nacionalidadPonderacion.put("Brasil", 0.5);
        nacionalidadPonderacion.put("Otro", 0.4);
    }

    public static boolean determinarAcceso(String nacionalidad) {
        double probabilidad = nacionalidadPonderacion.getOrDefault(nacionalidad, 0.5);
        return random.nextDouble() < probabilidad;
    }

    public static long simularTiempoProcesamiento() {
        // Simula entre 100 y 5000 ms
        return 100 + random.nextInt(4901);
    }
}

