package br.com.lucasmuner.vehiclefipe.service;

import br.com.lucasmuner.vehiclefipe.exception.FipeApiException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
public class ApiService implements IApiService{
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    @Override
    public String returnResponseJSON(String address) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(address))
                    .timeout(Duration.ofSeconds(15))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            return switch (response.statusCode()) {
                case 200 -> response.body();
                case 404 -> throw new FipeApiException("Código não encontrado.", 404);
                case 429 -> throw new FipeApiException("Muitas requisições. Tente em instantes.", 429);
                default  -> throw new FipeApiException(
                        "Erro na API (HTTP " + response.statusCode() + ").", response.statusCode());
            };

        } catch (IllegalArgumentException e) {
            throw new FipeApiException("Endereço inválido: " + address, 0);
        } catch (IOException e) {
            throw new FipeApiException("Falha de conexão com a API.", 0);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new FipeApiException("Requisição interrompida.", 0);
        }
    }
}