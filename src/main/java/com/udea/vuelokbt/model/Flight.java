package com.udea.vuelokbt.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

@Data
@RequiredArgsConstructor
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Setter
@Getter
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "idFlight")
    private Long idFlight;

    @Column(name = "nombreAvion", nullable = false, length = 80)
    private @NonNull String nombreAvion;

    @Column(name = "numeroVuelo", nullable = false, length = 80)
    private @NonNull String numeroVuelo;

    @Column(name = "origen", nullable = false, length = 80)
    private @NonNull String origen;

    @Column(name = "destino", nullable = false, length = 80)
    private @NonNull String destino;

    @Column(name = "capacidad", nullable = false, length = 80)
    private int capacidad;

    @Column(name = "rating", nullable = false, length = 80)
    @Min(value = 1, message = "ID should be greater than or equal to 1")
    @Max(value = 5, message = "ID should be lower than or equal to 5")
    private int rating;

    @Column(name = "planVuelo", nullable = false, length = 80)
    private long planVuelo;

    private Boolean cumplido;
}
