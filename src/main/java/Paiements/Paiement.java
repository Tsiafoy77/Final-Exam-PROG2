package Paiements;

import lombok.Getter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
public class Paiement {
   private int idPaiement;
    public double montant;
    private LocalDateTime dateHeurePaiement;
    private Frais frais;

    public Paiement(int idPaiement,double montant,LocalDateTime dateHeurePaiement,Frais frais) {
        this.idPaiement = idPaiement;
        this.montant = montant;
        this.dateHeurePaiement = dateHeurePaiement;
        this.frais=frais;


    }




    public String getStatutPaiement(Instant t) {
        String getStatutPaiement = "";
        if(t.isBefore(frais.deadline) && montant<frais.montantAPayer){
            return getStatutPaiement+="IN PROGRESS";
        } else if (t.isAfter(frais.deadline) && montant!=frais.montantAPayer) {
            return getStatutPaiement+="IN PROGRESS";
        } else if (t.isBefore(frais.deadline) && montant==frais.montantAPayer) {
            return getStatutPaiement+="IN PROGRESS";

        } else if (montant>frais.montantAPayer) {
            return getStatutPaiement+="IN PROGRESS";

        }

        return getStatutPaiement;
    }


}
