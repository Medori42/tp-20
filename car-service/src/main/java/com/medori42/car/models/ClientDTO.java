package com.medori42.car.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for receiving Client data.
 * Matches the Client service entity structure.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientDTO {
    private Long id;
    private String lastName;
    private Float age;
}
