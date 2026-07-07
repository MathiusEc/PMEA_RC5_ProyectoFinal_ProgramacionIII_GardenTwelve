package com.gardentwelve.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

public class AntApiService {

    private static final String CSV_PATH = "data/ant_data.csv";
    
    public static class AntData {
        public String cedula;
        public String tipoLicencia;
        public LocalDate vigenciaLicencia;
        public boolean tieneAntecedentes;
    }

    private static final Map<String, AntData> database = new HashMap<>();
    private static boolean loaded = false;

    private static void loadData() {
        if (loaded) return;
        File file = new File(CSV_PATH);
        if (!file.exists()) {
            loaded = true;
            return;
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) { isHeader = false; continue; }
                if (line.isBlank()) continue;

                String[] parts = line.split(";", -1);
                if (parts.length < 4) continue;

                AntData data = new AntData();
                data.cedula = parts[0].trim();
                data.tipoLicencia = parts[1].trim();
                try {
                    data.vigenciaLicencia = LocalDate.parse(parts[2].trim());
                } catch (DateTimeParseException e) {
                    data.vigenciaLicencia = LocalDate.now();
                }
                data.tieneAntecedentes = Boolean.parseBoolean(parts[3].trim());
                database.put(data.cedula, data);
            }
        } catch (Exception e) {
            System.err.println("Error loading ANT mock data: " + e.getMessage());
        }
        loaded = true;
    }

    public static AntData verificarConductor(String cedula) {
        loadData();
        return database.get(cedula);
    }
}
