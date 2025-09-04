package Etudiants;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.time.LocalDate;

@AllArgsConstructor
@Getter
public class Etudiant {
    private final int idEtudiant;
    private final String nom;
    private final String prenom;
    private final LocalDate DateEntree;
    private final Instant historiqueGroupe;

}
