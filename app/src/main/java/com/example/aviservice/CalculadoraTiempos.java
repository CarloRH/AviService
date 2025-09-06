package com.example.aviservice;

import java.util.List;

public class CalculadoraTiempos {
    public static double promedio(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) return 0;
        long suma = 0;
        for (Usuario u : usuarios) {
            suma += u.getTiempoProcesamiento();
        }
        return suma / (double) usuarios.size();
    }

    public static long maximo(List<Usuario> usuarios) {
        long max = Long.MIN_VALUE;
        for (Usuario u : usuarios) {
            if (u.getTiempoProcesamiento() > max) {
                max = u.getTiempoProcesamiento();
            }
        }
        return max == Long.MIN_VALUE ? 0 : max;
    }

    public static long minimo(List<Usuario> usuarios) {
        long min = Long.MAX_VALUE;
        for (Usuario u : usuarios) {
            if (u.getTiempoProcesamiento() < min) {
                min = u.getTiempoProcesamiento();
            }
        }
        return min == Long.MAX_VALUE ? 0 : min;
    }
}

