package jogo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InimigoCloneTeste {

    @Test
    @DisplayName("Deve clonar um Orc corretamente (mesmos dados, nova instância)")
    void testeClonarOrc() {
        // cria o protótipo
        Orc orcOriginal = new Orc();
        orcOriginal.x = 10;
        orcOriginal.y = 20;
        orcOriginal.vida = 100;
        orcOriginal.dano = 15;
        orcOriginal.arma = "Machado de Ferro";

        // clona o objeto
        Orc orcClone = (Orc) orcOriginal.clonar();

        // verifica se é uma nova instância na memória
        assertNotSame(orcOriginal, orcClone,
                "O clone deve ser um objeto diferente na memória (referências diferentes).");

        // Assert 2: Verifica se os dados foram copiados corretamente
        assertEquals(orcOriginal.x, orcClone.x);
        assertEquals(orcOriginal.y, orcClone.y);
        assertEquals(orcOriginal.vida, orcClone.vida);
        assertEquals(orcOriginal.dano, orcClone.dano);
        assertEquals(orcOriginal.arma, orcClone.arma);
    }

    @Test
    @DisplayName("Alterar o clone do Orc NÃO deve afetar o original")
    void testeIndependenciaDoCloneOrc() {

        Orc original = new Orc();
        original.vida = 100;
        original.arma = "Espada";

        Orc clone = (Orc) original.clonar();

        // modifica o clone
        clone.vida = 50;
        clone.arma = "Machado";

        // o original deve permanecer intacto
        assertEquals(100, original.vida, "A vida do original não deve mudar.");
        assertEquals("Espada", original.arma, "A arma do original não deve mudar.");

        // confirma que o clone mudou
        assertEquals(50, clone.vida);
        assertEquals("Machado", clone.arma);
    }

    @Test
    @DisplayName("Deve clonar um Mago corretamente (mesmos dados, nova instância)")
    void testeClonarMago() {

        Mago magoOriginal = new Mago();
        magoOriginal.x = 5;
        magoOriginal.y = 5;
        magoOriginal.vida = 60;
        magoOriginal.dano = 40;
        magoOriginal.mana = 200;


        Mago magoClone = (Mago) magoOriginal.clonar();

        // nova instância
        assertNotSame(magoOriginal, magoClone);

        // dados iguais
        assertEquals(magoOriginal.vida, magoClone.vida);
        assertEquals(magoOriginal.mana, magoClone.mana);
    }

    @Test
    @DisplayName("Alterar o clone do Mago NÃO deve afetar o original")
    void testeIndependenciaDoCloneMago() {

        Mago original = new Mago();
        original.mana = 100;

        Mago clone = (Mago) original.clonar();


        clone.mana = 0; // Gastou toda a mana


        assertEquals(100, original.mana, "A mana do original deve permanecer intacta.");
        assertEquals(0, clone.mana, "A mana do clone deve ter sido alterada.");
    }
}