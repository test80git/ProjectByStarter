package ru.kuzya.pogodaisstarter.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.kuznec.service.OpenWeatherService;


@RestController
@RequestMapping("api/v1/weather")
public class PogodaController {

    private final OpenWeatherService openWeatherService;

    public PogodaController(OpenWeatherService openWeatherService) {
        this.openWeatherService = openWeatherService;
    }

    @GetMapping("/temperature/")
    public ResponseEntity<?> getTemperature() {
        try {
            String temperature = openWeatherService.getTemperature();
            System.out.println("Температура: "+temperature);
            return ResponseEntity.ok("Температура в городе по умолчанию: " + temperature);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Служба погоды недоступна: " + e.getMessage());
        }
    }

    // Новый endpoint с параметром города
    @GetMapping("/temperature/{city}")
    public ResponseEntity<?> getTemperatureForCity(@PathVariable String city) {
        try {
            String temperature = openWeatherService.getTemperature(city);
            return ResponseEntity.ok("Температура в " + city + ": " + temperature);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Ошибка получения температуры для " + city + ": " + e.getMessage());
        }
    }

    @GetMapping("/temperature/byCity")
    public ResponseEntity<?> getTemperatureByCity(@RequestParam(required = false) String city) {
        try {
            if (city == null || city.isBlank()) {
                // Если город не указан - используем defaultCity
                String temperature = openWeatherService.getTemperature();
                return ResponseEntity.ok("Температура в городе по умолчанию: " + temperature);
            } else {
                String temperature = openWeatherService.getTemperature(city);
                return ResponseEntity.ok("Температура в " + city + ": " + temperature);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Ошибка получения температуры: " + e.getMessage());
        }
    }

    @PostMapping("/temperature/city")
    public ResponseEntity<?> getTemperatureBody(@RequestBody CityRequest request) {
        System.out.println("City: "+request);
        try {
            if (request == null ||  request.getCity().isBlank()) {
                // Если город не указан - используем defaultCity
                String temperature = openWeatherService.getTemperature();
                return ResponseEntity.ok("Температура в городе по умолчанию: " + temperature);
            } else {
                String temperature = openWeatherService.getTemperature(request.getCity());
                return ResponseEntity.ok("Температура в " + request + ": " + temperature);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Ошибка получения температуры: " + e.getMessage());
        }
    }


    // Аналогично для атмосферного давления
    @GetMapping("/atmosphere")
    public ResponseEntity<?> getAtmosphere() {
        try {
            String atmosphere = openWeatherService.getAtmosphere();
            return ResponseEntity.ok("Атмосфера в городе по умолчанию: " + atmosphere);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Служба погоды недоступна: " + e.getMessage());
        }
    }

    @GetMapping("/atmosphere/{city}")
    public ResponseEntity<?> getAtmosphereForCity(@PathVariable String city) {
        try {
            String atmosphere = openWeatherService.getAtmosphere(city);
            return ResponseEntity.ok("Атмосфера в " + city + ": " + atmosphere);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Ошибка получения атмосферы для " + city + ": " + e.getMessage());
        }
    }
}
