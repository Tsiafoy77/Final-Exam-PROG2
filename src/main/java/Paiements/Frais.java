package Paiements;

import Etudiants.Etudiant;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
@AllArgsConstructor
@Getter
public class Frais {
    private final int idFrais;
    private String label;
    private final double montantAPayer;
    public static final Instant deadline;
    private Etudiant Etudiant;
    private Paiement paiement;


}
