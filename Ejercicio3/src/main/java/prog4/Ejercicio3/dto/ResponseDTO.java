package prog4.Ejercicio3.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ResponseDTO {
    private Long id;
    private String nombre;
    private BigDecimal precio;
    private Integer stock;
    private String codigoSKU;
    private LocalDateTime fechaRegistro;
    private String estadoStock;
}
