package com.example.aviservice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnalizadorPatrones {
    public static Map<String, Double> promedioTiemposPorNacionalidad(List<Usuario> usuarios) {
        Map<String, Long> sumaTiempos = new HashMap<>();
        Map<String, Integer> conteo = new HashMap<>();
        for (Usuario u : usuarios) {
            String nac = u.getNacionalidad();
            sumaTiempos.put(nac, sumaTiempos.getOrDefault(nac, 0L) + u.getTiempoProcesamiento());
            conteo.put(nac, conteo.getOrDefault(nac, 0) + 1);
        }
        Map<String, Double> promedio = new HashMap<>();
        for (String nac : sumaTiempos.keySet()) {
            promedio.put(nac, sumaTiempos.get(nac) / (double) conteo.get(nac));
        }
        return promedio;
    }

    public static double correlacionNombreTiempo(List<Usuario> usuarios) {
        int n = usuarios.size();
        if (n == 0) return 0;
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0, sumY2 = 0;
        for (Usuario u : usuarios) {
            int x = u.getNombre().length();
            double y = u.getTiempoProcesamiento();
            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
            sumY2 += y * y;
        }
        double numerator = n * sumXY - sumX * sumY;
        double denominator = Math.sqrt((n * sumX2 - sumX * sumX) * (n * sumY2 - sumY * sumY));
        return denominator == 0 ? 0 : numerator / denominator;
    }

    public static Map<String, Integer> distribucionPorEdad(List<Usuario> usuarios) {
        Map<String, Integer> grupos = new HashMap<>();
        grupos.put("1-17", 0);
        grupos.put("18-35", 0);
        grupos.put("36-60", 0);
        grupos.put("61-100", 0);
        for (Usuario u : usuarios) {
            int edad = u.getEdad();
            if (edad >= 1 && edad <= 17) grupos.put("1-17", grupos.get("1-17") + 1);
            else if (edad <= 35) grupos.put("18-35", grupos.get("18-35") + 1);
            else if (edad <= 60) grupos.put("36-60", grupos.get("36-60") + 1);
            else grupos.put("61-100", grupos.get("61-100") + 1);
        }
        return grupos;
    }

    public static Usuario usuarioMenorTiempo(List<Usuario> usuarios) {
        Usuario menor = null;
        for (Usuario u : usuarios) {
            if (menor == null || u.getTiempoProcesamiento() < menor.getTiempoProcesamiento()) {
                menor = u;
            }
        }
        return menor;
    }
}

