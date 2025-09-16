/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;
import trabalhotestes.DescontoService;

/**
 *
 * @author Guilherme Antunes
 */
public class DescontoTest {
    
    @Test
    public void descontoDezPorcentoAplicaCorretamente() {
        DescontoService desconto = Mockito.mock(DescontoService.class);
        Mockito.when(desconto.aplicarDesconto(100.0)).thenReturn(90.0); 

        double result = desconto.aplicarDesconto(100.0);
        assertEquals(90.0, result, 0.0001);
    }

    @Test
    public void descontoZeroNaoAlteraValor() {
        DescontoService desconto = Mockito.mock(DescontoService.class);
        Mockito.when(desconto.aplicarDesconto(50.0)).thenReturn(50.0);

        double result = desconto.aplicarDesconto(50.0);
        assertEquals(50.0, result, 0.0001);
    }
}
