package com.example.demo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class QrCodeMain {

    private static final String API_URL = "http://localhost:8081/api/patients";
    private static final String PHP_URL = "http://192.168.1.185:8077/patient/";

    public static void main(String[] args) throws Exception {
        System.out.println("Démarrage du programme...");
        System.out.println("Récupération des patients...");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .GET()
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Impossible de récupérer les patients : HTTP " + response.statusCode());
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        List<Patient> patients = mapper.readValue(response.body(), new TypeReference<List<Patient>>() {});

        Path cdnDirectory = Path.of(System.getProperty("user.home"), "cdn", "patient");
        // Path cdnDirectory = Path.of(\"cdn\", \"patient\");
        Files.createDirectories(cdnDirectory);

        for (Patient patient : patients) {
            Path patientDirectory = cdnDirectory.resolve(String.valueOf(patient.getId()));
            Path qrFile = patientDirectory.resolve("qr-code.jpeg");

            if (Files.exists(qrFile)) {
                System.out.println("Patient " + patient.getId() + " : QR code déjà existant.");
                continue;
            }

            Files.createDirectories(patientDirectory);
            String qrContent = PHP_URL + patient.getId();
            BitMatrix matrix = new QRCodeWriter().encode(qrContent, BarcodeFormat.QR_CODE, 300, 300);
            MatrixToImageWriter.writeToPath(matrix, "JPEG", qrFile);

            System.out.println("Patient " + patient.getId() + " : QR code généré.");
        }

        System.out.println("Traitement terminé.");
    }
}
