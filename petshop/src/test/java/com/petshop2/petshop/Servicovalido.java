package com.petshop2.petshop;

import com.petshop2.petshop.model.Servico;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Servicovalido {
    @Test
    void deveCriarServicoValido() {
        Servico s = new Servico(1, "Banho", 50.0);
        assertEquals(1, s.getId());
        assertEquals("Banho", s.getNome());
        assertEquals(50.0, s.getPreco());
    }
}
