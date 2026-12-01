package br.com.lucasmuner.vehiclefipe.controller;

import br.com.lucasmuner.vehiclefipe.dto.ICodeName;
import br.com.lucasmuner.vehiclefipe.exception.FipeApiException;
import br.com.lucasmuner.vehiclefipe.exception.ParameterNullException;
import br.com.lucasmuner.vehiclefipe.model.Vehicle;
import br.com.lucasmuner.vehiclefipe.service.FipeService;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import static java.lang.IO.println;

@Component
public class MainController {
    private final Scanner SCANNER = new Scanner(System.in);
    private final FipeService FIPE_SERVICE;
    private final Map<String, String> PARAMETERS = new HashMap<>();

    public MainController(FipeService fipeService) {
        this.FIPE_SERVICE = fipeService;
    }

    public void executeApp() {
        PARAMETERS.clear();

        try {
            println("Digite o tipo de veículo: ");
            var type = SCANNER.nextLine().trim();
            print(FIPE_SERVICE.findBrands(type));

            println("Digite a marca do veículo: ");
            var brand = SCANNER.nextLine().trim();
            print(FIPE_SERVICE.findModels(type,brand));

            println("Digite o modelo do veículo: ");
            var model = SCANNER.nextLine().trim();

            List<Vehicle> vehicles = FIPE_SERVICE.findVehicles(type,brand,model);
            vehicles.forEach(System.out::println);

        } catch (FipeApiException | ParameterNullException e) {
            println(e.getMessage());
        }
    }

    private <T extends ICodeName> void print(List<T> items) {
        items.forEach(i -> println("Code: " + i.code() + " - Name: " + i.name()));
    }

}
