package ME2_TDD;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ServiceTestME {
        @Test
        @DisplayName("CT040 Alterar status")
        void ReservarUmExemplarQueEstaEmRestauracao(){
            //ARRANGE
            Exemplar exemplar = new Exemplar();
            exemplar.setStatus('5');

            //ACT
            boolean resultadoObtido = exemplar.alterarStatus('2');

            //ASSERT
            assertFalse(resultadoObtido);
            assertEquals('5', exemplar.getStatus());
        }
    @Test
    @DisplayName("CT052 Requalificar exemplar")
    void requalificarUmExemplarQueEstejaReservado(){

        //ARRANGE
        Exemplar exemplar = new Exemplar();
        exemplar.setStatus('2');
        exemplar.setQtdeEmprestimos(80);
        int resultadoEsperado = 10;

        //ACT
        int resultadoObtido = exemplar.requalificarExemplar(10);

        //ASSERT
        assertEquals(resultadoEsperado, resultadoObtido);
        assertEquals(10, exemplar.getQtdeEmprestimos());
    }
}
