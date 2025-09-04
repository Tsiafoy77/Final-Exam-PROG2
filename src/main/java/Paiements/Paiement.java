package Paiements;

import lombok.Getter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Locale;

@Getter
public class Paiement {
   private int idPaiement;
    public double montantPaye;
    private LocalDateTime dateHeurePaiement;
    private Frais frais;

    public Paiement() {
        this.idPaiement = idPaiement;
        this.montantPaye = montantPaye;
        this.dateHeurePaiement = dateHeurePaiement;
        this.frais=frais;


    }

    public Paiement(int idPaiement, double montantPaye, LocalDateTime dateHeurePaiement) {
    }

    public String getStatutPaiement(Instant t){
        return Paiement.stream().filter(frais.().isBefore(t))
    }

    private static Locale stream() {
    }


}
