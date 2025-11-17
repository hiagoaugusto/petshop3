package com.petshop2.petshop;

import com.petshop2.petshop.model.Servico;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrecoInvalido {
    @Test
    void deveLancarExcecaoParaPrecoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Servico(1, "Banho", -10);
        });
    }
}
