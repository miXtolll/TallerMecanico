package cesur.dam.autoplus.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Reparacion {

    private LocalDate fecha;

    private String motivo;

    private double importe;
}
