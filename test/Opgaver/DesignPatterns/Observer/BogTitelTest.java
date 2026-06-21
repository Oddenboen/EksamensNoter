package Opgaver.DesignPatterns.Observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BogTitelTest {

    @Test
    void etKoeb_automatiskInkoeb() {
        //Ved antal under 6, indkøb 10 mere. Så 6-1+10 = 15

        //Arrange
        BogTitel bogTitel = new BogTitel("Rodi's eventyr", 6);
        Kunde kunde = new Kunde("Hans");
        Indkoeber indkoeber = new Indkoeber("Køber");
        bogTitel.addObserver(indkoeber);

        //Act
        bogTitel.etKoeb(kunde);

        //Assert
        assertEquals(15,bogTitel.getAntal());

    }

    @Test
    void etKoeb_IngenautomatiskInkoeb() {
        // 8-1 = 7, så der burde ikke være genbestilling her

        //Arrange
        BogTitel bogTitel = new BogTitel("Rodi's eventyr", 8);
        Kunde kunde = new Kunde("Hans");
        Indkoeber indkoeber = new Indkoeber("Køber");
        bogTitel.addObserver(indkoeber);

        //Act
        bogTitel.etKoeb(kunde);

        //Assert
        assertEquals(7,bogTitel.getAntal());

    }
}