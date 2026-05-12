package pe.unas.demoapi2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import pe.unas.demoapi2.application.CalculadoraService;

public class CalculadoraServiceTest {
    CalculadoraService service = new CalculadoraService();

    @Test
    void sumar(){ 
        assertEquals(6, service.sumar(2, 4));
    }
    
    @Test
    void restar(){ 
        assertEquals(2, service.restar(4, 2));
    }
    
    @Test
    void dividir(){ 
        assertEquals(2, service.dividir(4, 2));
    }
    @Test
    void dividirPorCero(){ 
        assertThrows(ArithmeticException.class, () -> service.dividir(4, 0));
    }
}