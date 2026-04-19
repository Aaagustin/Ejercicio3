package prog4.Ejercicio3.service;

import org.springframework.stereotype.Service;
import prog4.Ejercicio3.dto.RequestDTO;
import prog4.Ejercicio3.dto.ResponseDTO;
import prog4.Ejercicio3.model.Producto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class ProductoService {
    private long idCounter = 0;
    private final List<Producto> productos = new CopyOnWriteArrayList<>();

    public ResponseDTO crearProducto(RequestDTO requestDTO) {
        Producto producto = mapearAProducto(requestDTO);
        synchronized (this) {
            producto.setId(++idCounter);
        }
        producto.setFechaRegistro(LocalDateTime.now());
        productos.add(producto);
        return mapearAResponse(producto);
    }

    private Producto mapearAProducto(RequestDTO requestDTO) {
        Producto producto = new Producto();
        producto.setNombre(requestDTO.getNombre());
        producto.setDescripcion(requestDTO.getDescripcion());
        producto.setPrecio(requestDTO.getPrecio());
        producto.setStock(requestDTO.getStock());
        producto.setEmailProveedor(requestDTO.getEmailProveedor());
        producto.setFechaVencimiento(requestDTO.getFechaVencimiento());
        producto.setCodigoSKU(requestDTO.getCodigoSKU());
        return producto;
    }

    private ResponseDTO mapearAResponse(Producto producto) {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setId(producto.getId());
        responseDTO.setNombre(producto.getNombre());
        responseDTO.setPrecio(producto.getPrecio());
        responseDTO.setStock(producto.getStock());
        responseDTO.setCodigoSKU(producto.getCodigoSKU());
        responseDTO.setFechaRegistro(producto.getFechaRegistro());
        responseDTO.setEstadoStock(calcularEstadoStock(producto.getStock()));
        return responseDTO;
    }

    private String calcularEstadoStock(Integer stock) {
        if (stock == 0) {
            return "SIN STOCK";
        }
        if (stock < 10) {
            return "STOCK BAJO";
        }
        return "DISPONIBLE";
    }
}
