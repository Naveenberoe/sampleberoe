package com.hybrid.framework.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class CsvDataUtil {

    private CsvDataUtil() {
    }

    public static Object[][] toDataProviderArray(String resourcePath) {
        try (InputStream input = CsvDataUtil.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalArgumentException("CSV resource not found: " + resourcePath);
            }

            List<String[]> rows = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
                rows = reader.lines()
                        .map(String::trim)
                        .filter(line -> !line.isEmpty())
                        .map(line -> line.split(","))
                        .collect(Collectors.toList());
            }

            if (rows.size() < 2) {
                return new Object[0][0];
            }

            String[] headers = rows.get(0);
            Object[][] data = new Object[rows.size() - 1][headers.length];

            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);
                for (int j = 0; j < headers.length; j++) {
                    data[i - 1][j] = j < row.length ? row[j].trim() : "";
                }
            }

            return data;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read CSV test data: " + resourcePath, e);
        }
    }
}
