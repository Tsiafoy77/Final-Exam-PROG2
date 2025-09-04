import Paiements.Frais;
import Paiements.Paiement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.List;



public class PaiementTest {
    private Paiement paiement1;
    private Paiement paiement2;
    private Frais frais;


    @BeforeEach
    void setUp() {
        paiement1=new Paiement(1,400000,"2025-01-07",500000);
    }


