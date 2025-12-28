package com.medori42.car.services;

import com.medori42.car.entities.Car;
import com.medori42.car.models.CarResponse;
import com.medori42.car.models.Client;
import com.medori42.car.models.ClientDTO;
import com.medori42.car.repositories.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing cars.
 */
@Service
public class CarService {
    @Autowired
    private CarRepository carRepository;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * URL of the client service via Gateway.
     */
    private static final String CLIENT_SERVICE_URL = "http://localhost:8888/CLIENT-SERVICE/api/client/";

    /**
     * Retrieves all cars with client details.
     * 
     * @return List of CarResponse
     */
    public List<CarResponse> findAll() {
        List<Car> cars = carRepository.findAll();

        return cars.stream()
                .map(this::mapToCarResponse)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a car by ID with client details.
     * 
     * @param id Car ID
     * @return CarResponse
     * @throws Exception if car not found
     */
    public CarResponse findById(Long id) throws Exception {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new Exception("Car not found with ID: " + id));

        return mapToCarResponse(car);
    }

    /**
     * Converts Car entity to CarResponse fetching client details.
     * 
     * @param car Car entity
     * @return CarResponse
     */
    private CarResponse mapToCarResponse(Car car) {
        Client client = null;
        try {
            ClientDTO clientDTO = restTemplate.getForObject(
                    CLIENT_SERVICE_URL + car.getClientId(),
                    ClientDTO.class);

            if (clientDTO != null) {
                client = new Client(
                        clientDTO.getId(),
                        clientDTO.getLastName(),
                        clientDTO.getAge() != null ? clientDTO.getAge().intValue() : null);
            }
        } catch (Exception e) {
            System.err.println("Error retrieving client: " + e.getMessage());
        }

        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .licensePlate(car.getLicensePlate())
                .client(client)
                .build();
    }
}
