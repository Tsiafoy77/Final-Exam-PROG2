package Paiements;

import lombok.Getter;

import java.time.Instant;
import java.time.LocalDateTime;


@Getter

public class TypePaiement extends Paiement{
    public TypePaiement(int idPaiement, double montantPaye, LocalDateTime dateHeurePaiement, double sommePaiement, TypePaiement typePaiement ) {
        super(idPaiement,montantPaye,dateHeurePaiement);
        this.sommePaiement = sommePaiement;
        this.typePaiement = typePaiement;
    }
    private final double sommePaiement;

    public enum TypeDePayment{
        Annuel,mensuel
    }
    private final TypePaiement typePaiement;


}
