package com.petshop2.petshop;

import com.petshop2.petshop.model.Pet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IdadeNegativa {

    @Test
    void deveLancarExcecaoParaIdadeNegativa() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Pet("Rex", -1, "Cachorro");
        });
    }
}

