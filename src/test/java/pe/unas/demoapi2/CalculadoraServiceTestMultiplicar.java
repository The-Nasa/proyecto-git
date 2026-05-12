package pe.unas.demoapi2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import pe.unas.demoapi2.application.CalculadoraService;

public class CalculadoraServiceTestMultiplicar {
    CalculadoraService service = new CalculadoraService();
    @Test
    void multiplicar(){ 
        assertEquals(8, service.multiplicar(2, 4));
    }
}
