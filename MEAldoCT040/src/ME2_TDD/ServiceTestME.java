package ME2_TDD;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ServiceTestME {
        @Test
        @DisplayName("CT040 Alterar status")
        void ReservarUmExemplarQueEstaEmRestauracao(){
            //arrange
            Exemplar exemplar = new Exemplar();
            exemplar.setStatus('5');

            //act
            boolean resultadoObtido = exemplar.alterarStatus('2');

            //assert
            assertFalse(resultadoObtido);
            assertEquals('5', exemplar.getStatus());
        }
    }
