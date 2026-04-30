package pe.unas.demoapi2.application;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProductoService {
    private List<String> productos = new ArrayList<>();
    public ProductoService(){
        productos.add("Laptop");
        productos.add("Smartphone");
        productos.add("Tablet");
        productos.add("Monitor");
    }
    public List<String> listar() {
        return productos;
    }
    public void agregar(String nombre) {
        productos.add(nombre);
    }
    public void eliminar(String nombre) {
        productos.remove(nombre);
    }

    public int total() {
        return productos.size();
    }
}
