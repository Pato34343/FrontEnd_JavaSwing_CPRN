package controlador;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import modelo.Pago;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class PagoController {
    private static final String API_URL = "http://localhost:3000/pagos";

    private HttpClient httpClient;
    private Gson gson;

    public PagoController() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }
    public List<Pago> listarPagos() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return gson.fromJson(response.body(), new TypeToken<List<Pago>>(){}.getType());
        } catch (Exception e) {
            System.out.println("Error al listar pagos: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    public boolean crearPago(Pago nuevoPago) {
        try {
            String jsonPago = gson.toJson(nuevoPago);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPago))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 201; // 201 significa "Creado exitosamente" en HTTP
        } catch (Exception e) {
            System.out.println("Error al crear pago: " + e.getMessage());
            return false;
        }
    }
    public boolean actualizarPago(int id, Pago pagoActualizado) {
        try {
            String jsonPago = gson.toJson(pagoActualizado);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/" + id))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonPago))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200; // 200 significa "OK"
        } catch (Exception e) {
            System.out.println("Error al actualizar pago: " + e.getMessage());
            return false;
        }
    }
    public boolean eliminarPago(int id) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/" + id))
                    .DELETE()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            System.out.println("Error al eliminar pago: " + e.getMessage());
            return false;
        }
    }
}