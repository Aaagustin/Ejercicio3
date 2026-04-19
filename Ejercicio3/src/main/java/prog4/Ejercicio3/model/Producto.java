package prog4.Ejercicio3.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Producto {
    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private String emailProveedor;
    private LocalDate fechaVencimiento;
    private String codigoSKU;
    private LocalDateTime fechaRegistro;
}
