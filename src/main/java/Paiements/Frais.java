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
    final double montantAPayer;
    Instant deadline;
    private Etudiant Etudiant;
    private Paiement paiement;


}
